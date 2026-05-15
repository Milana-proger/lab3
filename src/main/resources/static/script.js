const API_BASE = 'http://localhost:8080/api/mission';
const missionsContainer = document.getElementById('missionsContainer');
const refreshBtn = document.getElementById('refreshBtn');
const fileUpload = document.getElementById('fileUpload');
const uploadStatus = document.getElementById('uploadStatus');
const reportModal = document.getElementById('reportModal');
const reportTypeSelect = document.getElementById('reportTypeSelect');
const reportGenerateBtn = document.getElementById('reportGenerateBtn');
const notificationArea = document.getElementById('notificationArea');
let currentReportMissionId = null;

document.addEventListener('DOMContentLoaded', () => {
    loadMissions();
    refreshBtn.addEventListener('click', loadMissions);
    fileUpload.addEventListener('change', handleFilesUpload);
    reportGenerateBtn.addEventListener('click', generateReportAction);
    document.querySelector('.close-modal').addEventListener('click', closeReportModal);
    window.addEventListener('click', (e) => {
        if (e.target === reportModal) closeReportModal();
    });
});

async function loadMissions() {
    missionsContainer.innerHTML = '<p class="info-message">Загрузка...</p>';
    try {
        const response = await fetch(API_BASE);
        if (!response.ok) {
            const error = await parseError(response);
            showError(error);
            missionsContainer.innerHTML = '<p class="info-message">Не удалось загрузить миссии.</p>';
            return;
        }
        const missions = await response.json();
        renderMissions(missions);
    } catch (err) {
        showError('Ошибка сети: ' + err.message);
        missionsContainer.innerHTML = '<p class="info-message">Ошибка загрузки.</p>';
    }
}

function renderMissions(missions) {
    if (!missions || missions.length === 0) {
        missionsContainer.innerHTML = '<p class="info-message">Миссий нет.</p>';
        return;
    }
    const template = document.getElementById('missionCardTemplate');
    missionsContainer.innerHTML = '';
    missions.forEach(mission => {
        const clone = template.content.cloneNode(true);
        const card = clone.querySelector('.mission-card');
        card.dataset.missionId = mission.id; // технический ID для запросов
        fillCardHeader(card, mission);
        fillCardBody(card, mission);
        bindCardEvents(card);
        missionsContainer.appendChild(card);
    });
}

function fillCardHeader(card, mission) {
    card.querySelector('.mission-id').textContent = mission.missionId || 'Б/Н';
    card.querySelector('.mission-date').textContent = mission.date || '';
    card.querySelector('.mission-location').textContent = mission.location || '';
    card.querySelector('.mission-outcome').textContent = mission.outcome || '';
    const damageEl = card.querySelector('.mission-damage');
    if (mission.damageCost != null) {
        damageEl.textContent = `Ущерб: ${mission.damageCost}`;
    } else {
        damageEl.textContent = '';
    }
}

function fillCardBody(card, mission) {
    const body = card.querySelector('.card-body');
    body.innerHTML = '';

    if (mission.curse) {
        body.appendChild(createDetailSection('Проклятие', [
            { label: 'Название', value: mission.curse.name },
            { label: 'Уровень угрозы', value: mission.curse.threatLevel }
        ]));
    }

    if (mission.sorcerers && mission.sorcerers.length > 0) {
        const list = createListSection('Маги');
        const container = document.createElement('div');
        container.className = 'list-container';
        mission.sorcerers.forEach(s => {
            const item = document.createElement('div');
            item.className = 'list-item';
            item.innerHTML = `<p><strong>${escapeHtml(s.name)}</strong> (Ранг: ${escapeHtml(s.rank)})</p>`;
            container.appendChild(item);
        });
        list.appendChild(container);
        body.appendChild(list);
    }

    if (mission.techniques && mission.techniques.length > 0) {
        const list = createListSection('Техники');
        const container = document.createElement('div');
        container.className = 'list-container';
        mission.techniques.forEach(t => {
            const item = document.createElement('div');
            item.className = 'list-item';
            let info = `<p><strong>${escapeHtml(t.name)}</strong> (Тип: ${escapeHtml(t.type)}, Владелец: ${escapeHtml(t.owner)})`;
            if (t.damage != null) info += ` — Урон: ${t.damage}`;
            info += '</p>';
            item.innerHTML = info;
            container.appendChild(item);
        });
        list.appendChild(container);
        body.appendChild(list);
    }

    if (mission.note != null && mission.note.trim() !== '') {
        const noteSection = document.createElement('div');
        noteSection.className = 'detail-section';
        noteSection.innerHTML = `<h4>Примечание</h4><p class="note-text">${escapeHtml(mission.note)}</p>`;
        body.appendChild(noteSection);
    }

    if (mission.economicAssessment) {
        const assessment = mission.economicAssessment;
        const fields = [];
        if (assessment.totalDamageCost != null) fields.push({ label: 'Общий ущерб', value: assessment.totalDamageCost });
        if (assessment.infrastructureDamage != null) fields.push({ label: 'Ущерб инфраструктуре', value: assessment.infrastructureDamage });
        if (assessment.transportDamage != null) fields.push({ label: 'Ущерб транспорту', value: assessment.transportDamage });
        if (assessment.commercialDamage != null) fields.push({ label: 'Коммерческий ущерб', value: assessment.commercialDamage });
        if (assessment.recoveryEstimateDays != null) fields.push({ label: 'Дней на восстановление', value: assessment.recoveryEstimateDays });
        if (assessment.insuranceCovered != null) fields.push({ label: 'Застраховано', value: assessment.insuranceCovered ? 'Да' : 'Нет' });
        if (fields.length > 0) {
            body.appendChild(createDetailSection('Экономическая оценка', fields));
        }
    }

    if (mission.operationTimeLines && mission.operationTimeLines.length > 0) {
        const list = createListSection('Хронология операции');
        const container = document.createElement('div');
        container.className = 'list-container';
        mission.operationTimeLines.forEach(entry => {
            const item = document.createElement('div');
            item.className = 'list-item';
            let desc = escapeHtml(entry.description || '');
            item.innerHTML = `<p><strong>${escapeHtml(entry.timestamp)}</strong> (${escapeHtml(entry.type)}): ${desc}</p>`;
            container.appendChild(item);
        });
        list.appendChild(container);
        body.appendChild(list);
    }

    if (mission.enemyActivities && mission.enemyActivities.length > 0) {
        const list = createListSection('Действия противника');
        const container = document.createElement('div');
        container.className = 'list-container';
        mission.enemyActivities.forEach(act => {
            const item = document.createElement('div');
            item.className = 'list-item';
            let details = `<p><strong>${escapeHtml(act.behaviorType || '—')}</strong>`;
            if (act.targetPriority) details += ` | Приоритет: ${escapeHtml(act.targetPriority)}`;
            if (act.attackPatterns) details += ` | Атаки: ${escapeHtml(act.attackPatterns)}`;
            if (act.mobility) details += ` | Мобильность: ${escapeHtml(act.mobility)}`;
            if (act.escalationRisk) details += ` | Риск эскалации: ${escapeHtml(act.escalationRisk)}`;
            details += '</p>';
            item.innerHTML = details;
            container.appendChild(item);
        });
        list.appendChild(container);
        body.appendChild(list);
    }

    if (mission.civilianImpact) {
        const ci = mission.civilianImpact;
        const fields = [];
        if (ci.evacuated != null) fields.push({ label: 'Эвакуировано', value: ci.evacuated });
        if (ci.injured != null) fields.push({ label: 'Ранено', value: ci.injured });
        if (ci.missing != null) fields.push({ label: 'Пропало без вести', value: ci.missing });
        if (ci.publicExposureRisk) fields.push({ label: 'Риск воздействия', value: escapeHtml(ci.publicExposureRisk) });
        if (fields.length > 0) {
            body.appendChild(createDetailSection('Влияние на гражданских', fields));
        }
    }

    if (mission.environmentConditions) {
        const ec = mission.environmentConditions;
        const fields = [];
        if (ec.weather) fields.push({ label: 'Погода', value: escapeHtml(ec.weather) });
        if (ec.timeOfDay) fields.push({ label: 'Время суток', value: escapeHtml(ec.timeOfDay) });
        if (ec.visibility) fields.push({ label: 'Видимость', value: escapeHtml(ec.visibility) });
        if (ec.cursedEnergyDensity != null) fields.push({ label: 'Плотность проклятой энергии', value: ec.cursedEnergyDensity });
        if (fields.length > 0) {
            body.appendChild(createDetailSection('Окружающие условия', fields));
        }
    }
}

function createDetailSection(title, fields) {
    const section = document.createElement('div');
    section.className = 'detail-section';
    section.innerHTML = `<h4>${title}</h4>`;
    const grid = document.createElement('div');
    grid.className = 'detail-grid';
    fields.forEach(f => {
        const item = document.createElement('div');
        item.className = 'detail-item';
        item.innerHTML = `<span class="detail-label">${f.label}</span><span class="detail-value">${f.value}</span>`;
        grid.appendChild(item);
    });
    section.appendChild(grid);
    return section;
}

function createListSection(title) {
    const list = document.createElement('div');
    list.className = 'detail-section';
    list.innerHTML = `<h4>${title}</h4>`;
    return list;
}

function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

function bindCardEvents(card) {
    const expandBtn = card.querySelector('.btn-expand');
    const body = card.querySelector('.card-body');
    expandBtn.addEventListener('click', () => {
        body.classList.toggle('hidden');
        expandBtn.textContent = body.classList.contains('hidden') ? '▼' : '▲';
    });

    card.querySelector('.btn-report').addEventListener('click', () => {
        currentReportMissionId = card.dataset.missionId;
        reportModal.classList.remove('hidden');
    });

    card.querySelector('.btn-delete').addEventListener('click', async () => {
        if (confirm('Вы уверены, что хотите удалить эту миссию?')) {
            const id = card.dataset.missionId;
            try {
                const response = await fetch(`${API_BASE}/${id}`, { method: 'DELETE' });
                if (!response.ok) {
                    const error = await parseError(response);
                    showError(error);
                } else {
                    card.remove();
                    if (missionsContainer.children.length === 0) {
                        missionsContainer.innerHTML = '<p class="info-message">Миссий нет.</p>';
                    }
                }
            } catch (err) {
                showError('Ошибка при удалении: ' + err.message);
            }
        }
    });
}

async function handleFilesUpload() {
    const files = fileUpload.files;
    if (files.length === 0) return;

    uploadStatus.textContent = `Загрузка ${files.length} файл(ов)...`;
    let successCount = 0;
    let errorCount = 0;

    for (const file of files) {
        const formData = new FormData();
        formData.append('file', file);
        try {
            const response = await fetch(`${API_BASE}/upload`, {
                method: 'POST',
                body: formData
            });
            if (!response.ok) {
                const error = await parseError(response);
                showError(`Ошибка загрузки файла ${file.name}: ${error}`);
                errorCount++;
            } else {
                successCount++;
            }
        } catch (err) {
            showError(`Сетевая ошибка при загрузке ${file.name}: ${err.message}`);
            errorCount++;
        }
    }

    uploadStatus.textContent = successCount > 0 || errorCount === 0 ? `Успешно: ${successCount}` : '';
    if (errorCount > 0) {
        uploadStatus.textContent += ` Ошибок: ${errorCount}.`;
    }

    fileUpload.value = '';
    if (successCount > 0) {
        await loadMissions();
    }
}

function generateReportAction() {
    if (!currentReportMissionId) return;
    const type = reportTypeSelect.value;
    const url = `${API_BASE}/report/${currentReportMissionId}?type=${type}`;
    fetch(url)
        .then(response => {
            if (!response.ok) {
                return response.json().then(err => { throw new Error(err.message || 'Ошибка генерации отчёта'); });
            }
            return response.blob();
        })
        .then(blob => {
            const downloadUrl = window.URL.createObjectURL(blob);
            const a = document.createElement('a');
            a.href = downloadUrl;
            a.download = `mission_${currentReportMissionId}.txt`;
            document.body.appendChild(a);
            a.click();
            a.remove();
            window.URL.revokeObjectURL(downloadUrl);
            closeReportModal();
        })
        .catch(err => showError(err.message));
}

function closeReportModal() {
    reportModal.classList.add('hidden');
    currentReportMissionId = null;
}

async function parseError(response) {
    try {
        const body = await response.json();
        return body.message || `Ошибка сервера: ${response.status}`;
    } catch (e) {
        return `Ошибка ${response.status}`;
    }
}

function showError(message) {
    const notification = document.createElement('div');
    notification.className = 'notification';
    notification.textContent = message;
    notificationArea.appendChild(notification);
    setTimeout(() => notification.remove(), 6000);
}