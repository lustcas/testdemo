// ==================== 通用工具函数 ====================

// 显示加载动画
function showLoading(message = '加载中...') {
    removeLoading();
    const loadingDiv = document.createElement('div');
    loadingDiv.className = 'loading-overlay';
    loadingDiv.id = 'loadingOverlay';
    loadingDiv.innerHTML = `
        <div class="loading-spinner"></div>
        <div class="mt-3 text-center">
            <h5 class="text-primary">${message}</h5>
        </div>
    `;
    document.body.appendChild(loadingDiv);
}

// 隐藏加载动画
function removeLoading() {
    const loadingDiv = document.getElementById('loadingOverlay');
    if (loadingDiv) {
        loadingDiv.remove();
    }
}

// 显示消息提示
function showMessage(message, type = 'success', duration = 3000) {
    removeMessage();
    
    const toastDiv = document.createElement('div');
    toastDiv.className = `toast-container`;
    toastDiv.id = 'messageToast';
    
    const iconMap = {
        'success': 'fa-check-circle',
        'error': 'fa-times-circle',
        'warning': 'fa-exclamation-triangle',
        'info': 'fa-info-circle'
    };
    
    toastDiv.innerHTML = `
        <div class="toast toast-${type} show" role="alert">
            <div class="toast-body d-flex align-items-center">
                <i class="fa-solid ${iconMap[type]} me-2"></i>
                <span>${message}</span>
            </div>
        </div>
    `;
    
    document.body.appendChild(toastDiv);
    
    setTimeout(() => {
        removeMessage();
    }, duration);
}

// 移除消息提示
function removeMessage() {
    const toastDiv = document.getElementById('messageToast');
    if (toastDiv) {
        toastDiv.remove();
    }
}

// 显示确认对话框
function showConfirm(message, onConfirm, onCancel) {
    // 创建模态框
    const modalDiv = document.createElement('div');
    modalDiv.className = 'modal fade';
    modalDiv.id = 'confirmModal';
    modalDiv.setAttribute('tabindex', '-1');
    modalDiv.setAttribute('data-bs-backdrop', 'static');
    
    modalDiv.innerHTML = `
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title"><i class="fa-solid fa-circle-exclamation"></i> 确认操作</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <p class="mb-0">${message}</p>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
                    <button type="button" class="btn btn-primary" id="confirmBtn">确定</button>
                </div>
            </div>
        </div>
    `;
    
    document.body.appendChild(modalDiv);
    
    const modal = new bootstrap.Modal(modalDiv);
    modal.show();
    
    // 绑定确定按钮事件
    document.getElementById('confirmBtn').addEventListener('click', function() {
        modal.hide();
        if (onConfirm) {
            onConfirm();
        }
    });
    
    // 绑定关闭事件
    modalDiv.addEventListener('hidden.bs.modal', function() {
        modalDiv.remove();
        if (onCancel) {
            onCancel();
        }
    });
}

// 显示输入对话框
function showPrompt(title, placeholder = '', defaultValue = '', onConfirm, onCancel) {
    const modalDiv = document.createElement('div');
    modalDiv.className = 'modal fade';
    modalDiv.id = 'promptModal';
    modalDiv.setAttribute('tabindex', '-1');
    modalDiv.setAttribute('data-bs-backdrop', 'static');
    
    modalDiv.innerHTML = `
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title"><i class="fa-solid fa-pen-to-square"></i> ${title}</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <input type="text" class="form-control" id="promptInput" placeholder="${placeholder}" value="${defaultValue}">
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
                    <button type="button" class="btn btn-primary" id="promptConfirmBtn">确定</button>
                </div>
            </div>
        </div>
    `;
    
    document.body.appendChild(modalDiv);
    
    const modal = new bootstrap.Modal(modalDiv);
    modal.show();
    
    const input = document.getElementById('promptInput');
    input.focus();
    input.select();
    
    // 绑定确定按钮事件
    document.getElementById('promptConfirmBtn').addEventListener('click', function() {
        const value = input.value.trim();
        if (value) {
            modal.hide();
            if (onConfirm) {
                onConfirm(value);
            }
        } else {
            showMessage('请输入内容', 'warning');
            input.focus();
        }
    });
    
    // 绑定回车事件
    input.addEventListener('keypress', function(e) {
        if (e.key === 'Enter') {
            document.getElementById('promptConfirmBtn').click();
        }
    });
    
    // 绑定关闭事件
    modalDiv.addEventListener('hidden.bs.modal', function() {
        modalDiv.remove();
        if (onCancel) {
            onCancel();
        }
    });
}

// 格式化日期
function formatDate(dateStr, format = 'YYYY-MM-DD') {
    if (!dateStr) return '-';
    
    const date = new Date(dateStr);
    if (isNaN(date.getTime())) return dateStr;
    
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    const hours = String(date.getHours()).padStart(2, '0');
    const minutes = String(date.getMinutes()).padStart(2, '0');
    const seconds = String(date.getSeconds()).padStart(2, '0');
    
    return format
        .replace('YYYY', year)
        .replace('MM', month)
        .replace('DD', day)
        .replace('HH', hours)
        .replace('mm', minutes)
        .replace('ss', seconds);
}

// 格式化文件大小
function formatFileSize(bytes) {
    if (bytes === 0) return '0 B';
    
    const k = 1024;
    const sizes = ['B', 'KB', 'MB', 'GB', 'TB'];
    const i = Math.floor(Math.log(bytes) / Math.log(k));
    
    return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i];
}

// 复制到剪贴板
function copyToClipboard(text, successMessage = '已复制到剪贴板') {
    if (navigator.clipboard && navigator.clipboard.writeText) {
        navigator.clipboard.writeText(text).then(() => {
            showMessage(successMessage, 'success');
        }).catch(err => {
            fallbackCopyToClipboard(text, successMessage);
        });
    } else {
        fallbackCopyToClipboard(text, successMessage);
    }
}

// 备用复制方法
function fallbackCopyToClipboard(text, successMessage) {
    const textArea = document.createElement('textarea');
    textArea.value = text;
    textArea.style.position = 'fixed';
    textArea.style.left = '-9999px';
    document.body.appendChild(textArea);
    textArea.select();
    
    try {
        document.execCommand('copy');
        showMessage(successMessage, 'success');
    } catch (err) {
        showMessage('复制失败', 'error');
    }
    
    document.body.removeChild(textArea);
}

// 防抖函数
function debounce(func, wait = 300) {
    let timeout;
    return function executedFunction(...args) {
        const later = () => {
            clearTimeout(timeout);
            func(...args);
        };
        clearTimeout(timeout);
        timeout = setTimeout(later, wait);
    };
}

// 节流函数
function throttle(func, limit = 300) {
    let inThrottle;
    return function(...args) {
        if (!inThrottle) {
            func.apply(this, args);
            inThrottle = true;
            setTimeout(() => inThrottle = false, limit);
        }
    };
}

// 验证邮箱格式
function isValidEmail(email) {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
}

// 验证手机号格式
function isValidPhone(phone) {
    const phoneRegex = /^1[3-9]\d{9}$/;
    return phoneRegex.test(phone);
}

// 验证身份证号格式
function isValidIdCard(idCard) {
    const idCardRegex = /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/;
    return idCardRegex.test(idCard);
}

// 获取URL参数
function getUrlParam(name) {
    const urlParams = new URLSearchParams(window.location.search);
    return urlParams.get(name);
}

// 设置URL参数
function setUrlParam(name, value) {
    const url = new URL(window.location);
    url.searchParams.set(name, value);
    window.history.pushState({}, '', url);
}

// 移除URL参数
function removeUrlParam(name) {
    const url = new URL(window.location);
    url.searchParams.delete(name);
    window.history.pushState({}, '', url);
}

// 下载文件
function downloadFile(url, filename) {
    const link = document.createElement('a');
    link.href = url;
    link.download = filename || '';
    link.style.display = 'none';
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
}

// 预览图片
function previewImage(url) {
    const modalDiv = document.createElement('div');
    modalDiv.className = 'modal fade';
    modalDiv.id = 'imagePreviewModal';
    modalDiv.setAttribute('tabindex', '-1');
    
    modalDiv.innerHTML = `
        <div class="modal-dialog modal-lg modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">图片预览</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body text-center">
                    <img src="${url}" class="img-fluid" alt="预览图片">
                </div>
            </div>
        </div>
    `;
    
    document.body.appendChild(modalDiv);
    
    const modal = new bootstrap.Modal(modalDiv);
    modal.show();
    
    modalDiv.addEventListener('hidden.bs.modal', function() {
        modalDiv.remove();
    });
}

// 统计字符数
function countCharacters(text) {
    return {
        total: text.length,
        chinese: (text.match(/[\u4e00-\u9fa5]/g) || []).length,
        english: (text.match(/[a-zA-Z]/g) || []).length,
        number: (text.match(/[0-9]/g) || []).length,
        space: (text.match(/\s/g) || []).length
    };
}

// 生成随机字符串
function generateRandomString(length = 8) {
    const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
    let result = '';
    for (let i = 0; i < length; i++) {
        result += chars.charAt(Math.floor(Math.random() * chars.length));
    }
    return result;
}

// 检查浏览器支持
function checkBrowserSupport() {
    const userAgent = navigator.userAgent;
    let browser = 'unknown';
    
    if (userAgent.indexOf('Chrome') > -1) {
        browser = 'Chrome';
    } else if (userAgent.indexOf('Firefox') > -1) {
        browser = 'Firefox';
    } else if (userAgent.indexOf('Safari') > -1) {
        browser = 'Safari';
    } else if (userAgent.indexOf('Edge') > -1) {
        browser = 'Edge';
    } else if (userAgent.indexOf('MSIE') > -1 || userAgent.indexOf('Trident/') > -1) {
        browser = 'IE';
    }
    
    return {
        browser: browser,
        userAgent: userAgent,
        isMobile: /Android|webOS|iPhone|iPad|iPod|BlackBerry|IEMobile|Opera Mini/i.test(userAgent)
    };
}

// 页面滚动到指定位置
function scrollToElement(element, offset = 0) {
    const targetElement = typeof element === 'string' ? document.querySelector(element) : element;
    if (targetElement) {
        const targetPosition = targetElement.getBoundingClientRect().top + window.pageYOffset - offset;
        window.scrollTo({
            top: targetPosition,
            behavior: 'smooth'
        });
    }
}

// 获取元素相对于视口的位置
function getElementPosition(element) {
    const rect = element.getBoundingClientRect();
    return {
        top: rect.top,
        right: rect.right,
        bottom: rect.bottom,
        left: rect.left,
        width: rect.width,
        height: rect.height
    };
}

// 检查元素是否在视口中
function isElementInViewport(element) {
    const rect = element.getBoundingClientRect();
    return (
        rect.top >= 0 &&
        rect.left >= 0 &&
        rect.bottom <= (window.innerHeight || document.documentElement.clientHeight) &&
        rect.right <= (window.innerWidth || document.documentElement.clientWidth)
    );
}