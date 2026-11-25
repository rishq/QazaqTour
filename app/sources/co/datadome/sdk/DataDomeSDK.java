package co.datadome.sdk;

import android.app.Application;
import android.content.pm.PackageManager;
import android.view.MotionEvent;
import co.datadome.sdk.internal.g;
import defpackage.i1f;
import defpackage.kbt;
import defpackage.swi;
import defpackage.xv3;
import defpackage.y83;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class DataDomeSDK {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum BackBehaviour {
        GO_BACKGROUND,
        BLOCKED,
        GO_BACK
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum Events {
        NULL_CONTEXT("empty applicationRef"),
        RESPONSE_VALIDATION("response validation"),
        CAPTCHA_SUCCESS("captcha success"),
        CAPTCHA_FAILURE("captcha failure"),
        TOUCH_DOWN("touch down"),
        TOUCH_UP("touch up"),
        TOUCH_MOVE("touch move"),
        SWIPE_LEFT("swipe left"),
        SWIPE_RIGHT("swipe right"),
        UNKNOWN_TOUCH_EVENT("Unknown touch event");

        String value;

        Events(String str) {
            this.value = str;
        }

        public DataDomeEvent getEvent(String str) {
            return new DataDomeEvent(ordinal(), this.value, str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public enum ResponseType {
        BLOCK,
        HARD_BLOCK,
        DEVICE_CHECK,
        REDIRECT,
        TRAP
    }

    public static Builder with(Application application, String str, String str2) {
        return new Builder(application, str, str2, null);
    }

    public static Builder with(Application application, String str, String str2, DataDomeConfiguration dataDomeConfiguration) {
        return new Builder(application, str, str2, dataDomeConfiguration);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Builder extends d {
        public static final /* synthetic */ int C = 0;
        public final ExecutorService A = Executors.newFixedThreadPool(2);
        public final e B = new e(this);

        public Builder(Application application, String str, String str2, DataDomeConfiguration dataDomeConfiguration) throws PackageManager.NameNotFoundException {
            h(application, str, str2, dataDomeConfiguration);
        }

        public Builder activateDatadomeLogger(Boolean bool) {
            d.i(bool);
            return this;
        }

        public Map<String, String> addDataDomeHeaders(Map<String, String> map) {
            return e(map);
        }

        @Deprecated
        public Builder agent(String str) {
            this.e = str;
            return this;
        }

        public Builder backBehaviour(BackBehaviour backBehaviour) {
            this.g = backBehaviour;
            return this;
        }

        @Deprecated
        public Builder bypassAcceptHeader(Boolean bool) {
            this.f = bool;
            return this;
        }

        @Deprecated
        public void clearDataDomeCookie() {
            o();
        }

        public String getCookie() {
            return p();
        }

        public String getCookieWithAttributes() {
            return q();
        }

        @Deprecated
        public void handleResponse(Integer num, Map<String, String> map, int i, String str, String str2) {
            try {
                handleResponse(num, map, i, str, new URL(str2));
            } catch (MalformedURLException e) {
                i1f.q(e);
            }
        }

        public void handleTouchEvent(MotionEvent motionEvent) {
            this.B.b(motionEvent);
        }

        public Boolean isBypassingAcceptHeader() {
            return this.f;
        }

        public Builder listener(DataDomeSDKListener dataDomeSDKListener) {
            this.l = dataDomeSDKListener;
            return this;
        }

        public void logEvent(int i, String str, String str2) {
            logEvent(new DataDomeEvent(i, str, str2));
        }

        public void logTouchDownEvent(float f, float f2) {
            this.B.a(f, f2);
        }

        public void logTouchMoveEvent(float f, float f2) {
            this.B.c(f, f2);
        }

        public void logTouchUpEvent(float f, float f2) {
            this.B.d(f, f2);
        }

        public Builder manualListener(DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener) {
            this.m = dataDomeSDKManualIntegrationListener;
            return this;
        }

        public kbt process(kbt kbtVar, Map<String, String> map, String str, xv3 xv3Var) {
            if (DataDomeUtils.isValidParameter(this.j).booleanValue()) {
                return a(kbtVar, map, str, xv3Var);
            }
            throw new g();
        }

        public void setCookie(String str) {
            j(str);
        }

        public Builder setResponsePageLanguage(String str) {
            this.q = str;
            return this;
        }

        public Boolean verifyResponse(String str, Map<String, String> map) {
            this.j = str;
            logEvent(Events.RESPONSE_VALIDATION.getEvent("sdk"));
            return verifyResponse(str, map, -1);
        }

        public void logEvent(Events events, String str) {
            logEvent(events.getEvent(str));
        }

        @Deprecated
        public void handleResponse(Integer num, Map<String, String> map, int i, String str, URL url) {
            handleResponse(num, map, str, url);
        }

        public void handleResponse(Integer num, Map<String, String> map, String str, URL url) {
            swi.s(this.A, new y83(this, num, map, str, url));
        }

        @Deprecated
        public void handleResponse(Map<String, String> map, int i, String str, String str2) {
            handleResponse((Integer) null, map, i, str, str2);
        }

        @Deprecated
        public void handleResponse(Map<String, String> map, int i, String str, URL url) {
            handleResponse((Integer) null, map, i, str, url);
        }

        @Deprecated
        public Boolean verifyResponse(String str, Map<String, String> map, int i) {
            this.j = str;
            logEvent(Events.RESPONSE_VALIDATION.getEvent("sdk"));
            return d(str, map);
        }

        public void handleResponse(Map<String, String> map, String str, URL url) {
            handleResponse((Integer) null, map, str, url);
        }
    }
}
