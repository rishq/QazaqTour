package com.userleap;

import defpackage.czw;
import defpackage.ezw;
import defpackage.fbu;
import defpackage.u;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001(B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010 \u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\nR\u0011\u0010\"\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b!\u0010\nR\u0011\u0010&\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/userleap/SprigEvent;", "", "Lcom/userleap/EventName;", "name", "Lorg/json/JSONObject;", "data", "<init>", "(Lcom/userleap/EventName;Lorg/json/JSONObject;)V", "", "toString", "()Ljava/lang/String;", "component1", "()Lcom/userleap/EventName;", "component2", "()Lorg/json/JSONObject;", "copy", "(Lcom/userleap/EventName;Lorg/json/JSONObject;)Lcom/userleap/SprigEvent;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/userleap/EventName;", "getName", "Lorg/json/JSONObject;", "getData", "getSurveyId", "()Ljava/lang/Integer;", "surveyId", "getReason", "reason", "getLogMessage", "logMessage", "Lezw;", "getLogLevel", "()Lezw;", "logLevel", "Companion", "czw", "userleap_release"}, k = 1, mv = {1, 8, 0})
public final /* data */ class SprigEvent {
    public static final czw Companion = new czw();
    private final JSONObject data;
    private final EventName name;

    public SprigEvent(EventName eventName, JSONObject jSONObject) {
        eventName.getClass();
        this.name = eventName;
        this.data = jSONObject;
    }

    public static /* synthetic */ SprigEvent copy$default(SprigEvent sprigEvent, EventName eventName, JSONObject jSONObject, int i, Object obj) {
        if ((i & 1) != 0) {
            eventName = sprigEvent.name;
        }
        if ((i & 2) != 0) {
            jSONObject = sprigEvent.data;
        }
        return sprigEvent.copy(eventName, jSONObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EventName getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JSONObject getData() {
        return this.data;
    }

    public final SprigEvent copy(EventName name, JSONObject data) {
        name.getClass();
        return new SprigEvent(name, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprigEvent)) {
            return false;
        }
        SprigEvent sprigEvent = (SprigEvent) other;
        return this.name == sprigEvent.name && Intrinsics.f(this.data, sprigEvent.data);
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final ezw getLogLevel() {
        JSONObject jSONObject = this.data;
        String strOptString = jSONObject != null ? jSONObject.optString("log.level") : null;
        if (strOptString == null) {
            return ezw.INFO;
        }
        try {
            String upperCase = strOptString.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            return ezw.valueOf(upperCase);
        } catch (IllegalArgumentException unused) {
            return ezw.INFO;
        }
    }

    public final String getLogMessage() {
        JSONObject jSONObject = this.data;
        if (jSONObject == null || !jSONObject.has("log.message")) {
            return "";
        }
        String strOptString = jSONObject.optString("log.message");
        strOptString.getClass();
        return strOptString;
    }

    public final EventName getName() {
        return this.name;
    }

    public final String getReason() {
        String strOptString;
        JSONObject jSONObject = this.data;
        if (jSONObject == null || (strOptString = jSONObject.optString("reason")) == null || strOptString.length() <= 0) {
            return null;
        }
        return strOptString;
    }

    public final Integer getSurveyId() {
        JSONObject jSONObject = this.data;
        if (jSONObject == null || !jSONObject.has("survey.id")) {
            return null;
        }
        return Integer.valueOf(jSONObject.optInt("survey.id"));
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        JSONObject jSONObject = this.data;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public String toString() {
        String logMessage = getLogMessage();
        Integer surveyId = getSurveyId();
        String strF = surveyId != null ? fbu.f(surveyId.intValue(), ", surveyId: ") : "";
        String reason = getReason();
        String strConcat = reason != null ? ", reason: ".concat(reason) : "";
        int length = logMessage.length();
        EventName eventName = this.name;
        if (length <= 0) {
            return eventName + strF + strConcat;
        }
        ezw logLevel = getLogLevel();
        StringBuilder sb = new StringBuilder();
        sb.append(eventName);
        sb.append(": message: ");
        sb.append(logMessage);
        sb.append(", level: ");
        sb.append(logLevel);
        return u.p(sb, strF, strConcat);
    }
}
