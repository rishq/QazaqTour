window.Sprig = function() {
    S._queue.push(arguments);
};
let S = window.Sprig;
S._queue = [];

function configure(environmentId, mobileHeadersJSON) {
    S.mobileHeadersJSON = mobileHeadersJSON;
    S.config = {
        _API_URL: 'https://api.sprig.com',
        envId: environmentId,
        controllerSDKURL: 'shim.js',
        viewSDKURL: 'sprig-web-view-sdk-latest.js',
        isMobileSDK: true,
    };
    const script = document.createElement('script');
    script.async = 1;
    script.src = S.config.controllerSDKURL;
    const anchor = document.getElementsByTagName('script')[0];
    anchor.parentNode.insertBefore(script, anchor);
}

function handleSurveyCallback(result, callbackId) {
    if (!callbackId) {
        return Sprig.dismissActiveSurvey()
    }
    const surveyIdKey = 'survey.id'
    result[surveyIdKey] = result[surveyIdKey] || 0
    result.delay = result.delay || 0
    if (result.surveyState !== 'ready') {
        window.android_hook.surveyCallback(callbackId, result.surveyState, JSON.stringify(result));
    } else {
        const surveyReadyCallback = (data) => {
            const callbackData = {
              ...result,
              ...data
            };
            window.android_hook.surveyCallback(callbackId, 'ready', JSON.stringify(callbackData));
            Sprig.removeListener('survey.appeared', surveyReadyCallback);
        };
        Sprig('addListener', 'survey.appeared', surveyReadyCallback);
    }
}

Sprig('addListener', 'sdk.ready', (data) => {
    window.android_hook.sdkReady(JSON.stringify(data));
});
Sprig('addListener', 'survey.will.present', (status) => {
    window.android_hook.surveyWillPresent(JSON.stringify(status));
});
Sprig('addListener', 'survey.presented', (status) => {
    window.android_hook.surveyPresented(JSON.stringify(status));
});
Sprig('addListener', 'survey.width', (data) => {
    window.android_hook.surveyWidth(JSON.stringify(data));
});
Sprig('addListener', 'survey.height', (data) => {
    window.android_hook.surveyHeight(JSON.stringify(data));
});
Sprig('addListener', 'survey.closeRequested', (status) => {
    window.android_hook.surveyWillDismiss(JSON.stringify(status));
});
Sprig('addListener', 'survey.willClose', (status) => {
    window.android_hook.surveyWillClose(JSON.stringify(status));
});
Sprig('addListener', 'survey.closed', (status) => {
    window.android_hook.surveyClosed(JSON.stringify(status));
});
Sprig('addListener', 'visitor.id.updated', (payload) => {
    window.android_hook.visitorIdUpdated(payload.visitorId, JSON.stringify(payload));
});
Sprig('addListener', 'replay.capture', (data) => {
    window.android_hook.scheduleOrCaptureReplay(JSON.stringify(data));
});
Sprig.mobileTrackEvent = async (event, userId, partnerAnonymousId, properties, callbackId) => {
    const payload = { eventName: event };
    if (userId) payload.userId = userId;
    if (partnerAnonymousId) payload.anonymousId = partnerAnonymousId;
    if (properties) payload.properties = properties;
    const result = await Sprig.identifyAndTrack(payload);
    handleSurveyCallback(result, callbackId);
}
Sprig.mobileDisplaySurvey = async (surveyId, callbackId) => {
    const result = await Sprig.displaySurvey(surveyId);
    handleSurveyCallback(result, callbackId);
}
Sprig.mobileIdentifyAndSetAttributes = (userId, partnerAnonymousId, attributes) => {
    const payload = { };
    if (attributes) payload.attributes = attributes;
    if (userId) payload.userId = userId;
    if (partnerAnonymousId) payload.anonymousId = partnerAnonymousId;
    Sprig('identifyAndSetAttributes', payload);
}

const eventListener = function (e) {
    window.android_hook.onSdkEvent(e.name, JSON.stringify(e));
};
Sprig.addEventListener = (event) => {
    Sprig('addListener', event, eventListener);
}

Sprig.removeEventListener = (event) => {
    Sprig('removeListener', event, eventListener);
}

// Unlike the other tracked events, question.answered doesn't include the name in the payload
Sprig('addListener', 'question.answered', (payload) => {
    window.android_hook.onSdkEvent('question.answered', JSON.stringify(payload));
});
Sprig('addListener', 'display.inAppBrowser', (payload) => {
    window.android_hook.onSdkEvent('display.inAppBrowser', JSON.stringify(payload));
});

// Replace default console functions with custom functions to push events to the WebView Controller
function createMessageJson(level, message) {
    return JSON.stringify({
        type: 'jsConsoleMessage',
        level: level,
        message: message,
    });
}

function captureConsoleLog(msg) {
    window.android_hook.postJSConsoleMessage(createMessageJson('log', msg));
}

function captureConsoleError(msg) {
    window.android_hook.postJSConsoleMessage(createMessageJson('error', msg))
}

function captureConsoleWarning(msg) {
    window.android_hook.postJSConsoleMessage(createMessageJson('warn', msg))
}

window.console.log = captureConsoleLog
window.console.error = captureConsoleError
window.console.warn = captureConsoleWarning

// Text field focus tracking for keyboard handling
function isTextInputElement(el) {
    return el && el.matches && el.matches('input[type="text"], input[type="search"], input[type="email"], input[type="password"], input:not([type]), textarea, [contenteditable="true"]');
}

// Close button position sync for native scroll view and keyboard adjustment
window.updateCloseButtonPosition = function(scrollY, keyboardOffset) {
    var btn = document.querySelector('.conversational-close-btn');
    if (btn) {
        var totalOffset = scrollY + (keyboardOffset || 0);
        btn.style.top = totalOffset + 'px';
    }
};

function sendTextFieldRect(el) {
    const rect = el.getBoundingClientRect();
    window.android_hook.textFieldFocused(JSON.stringify({
        top: rect.top,
        left: rect.left,
        width: rect.width,
        height: rect.height,
        bottom: rect.bottom,
        right: rect.right
    }));
}

// Handle initial focus on text fields
document.addEventListener('focusin', (event) => {
    const el = event.target;
    if (isTextInputElement(el)) {
        sendTextFieldRect(el);
    }
});

// Handle taps on already-focused text fields (keyboard re-appears without focusin firing)
document.addEventListener('touchstart', (event) => {
    const el = event.target;
    if (isTextInputElement(el) && document.activeElement === el) {
        // Field is already focused - send rect again for keyboard re-appearance
        sendTextFieldRect(el);
    }
}, { passive: true });

// Handle text field blur for keyboard dismiss detection
document.addEventListener('focusout', (event) => {
    const el = event.target;
    if (isTextInputElement(el)) {
        window.android_hook.textFieldBlurred();
    }
});

// Handle text field position changes during input (e.g., auto-expanding textareas)
// Debounced to avoid excessive updates during rapid typing
let inputDebounceTimer = null;
document.addEventListener('input', (event) => {
    const el = event.target;
    if (isTextInputElement(el)) {
        if (inputDebounceTimer) {
            clearTimeout(inputDebounceTimer);
        }
        inputDebounceTimer = setTimeout(() => {
            sendTextFieldRect(el);
            inputDebounceTimer = null;
        }, 100);
    }
});