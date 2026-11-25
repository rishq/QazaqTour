package com.userleap;

import defpackage.rr4;
import defpackage.v39;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\u0010\u0011J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007HÆ\u0003J\u0017\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0017\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\u0085\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0001J\u0013\u00100\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R2\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001b¨\u00065"}, d2 = {"Lcom/userleap/EventPayload;", "", "event", "", "userId", "partnerAnonymousId", "properties", "", "resultCallback", "Lkotlin/Function1;", "Lcom/userleap/SprigSurveyResult;", "", "shouldShowSurveyCallback", "Lkotlin/Function0;", "", "callback", "Lcom/userleap/SurveyState;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getCallback$annotations", "()V", "getCallback", "()Lkotlin/jvm/functions/Function1;", "setCallback", "(Lkotlin/jvm/functions/Function1;)V", "getEvent", "()Ljava/lang/String;", "setEvent", "(Ljava/lang/String;)V", "getPartnerAnonymousId", "setPartnerAnonymousId", "getProperties", "()Ljava/util/Map;", "setProperties", "(Ljava/util/Map;)V", "getResultCallback", "setResultCallback", "getShouldShowSurveyCallback", "()Lkotlin/jvm/functions/Function0;", "getUserId", "setUserId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "userleap_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class EventPayload {
    private Function1<? super SurveyState, Unit> callback;
    private String event;
    private String partnerAnonymousId;
    private Map<String, ? extends Object> properties;
    private Function1<? super SprigSurveyResult, Unit> resultCallback;
    private final Function0<Boolean> shouldShowSurveyCallback;
    private String userId;

    public /* synthetic */ EventPayload(String str, String str2, String str3, Map map, Function1 function1, Function0 function0, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : function1, (i & 32) != 0 ? null : function0, (i & 64) != 0 ? null : function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventPayload copy$default(EventPayload eventPayload, String str, String str2, String str3, Map map, Function1 function1, Function0 function0, Function1 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eventPayload.event;
        }
        if ((i & 2) != 0) {
            str2 = eventPayload.userId;
        }
        if ((i & 4) != 0) {
            str3 = eventPayload.partnerAnonymousId;
        }
        if ((i & 8) != 0) {
            map = eventPayload.properties;
        }
        if ((i & 16) != 0) {
            function1 = eventPayload.resultCallback;
        }
        if ((i & 32) != 0) {
            function0 = eventPayload.shouldShowSurveyCallback;
        }
        if ((i & 64) != 0) {
            function2 = eventPayload.callback;
        }
        Function0 function3 = function0;
        Function1 function4 = function2;
        Function1 function5 = function1;
        String str4 = str3;
        return eventPayload.copy(str, str2, str4, map, function5, function3, function4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPartnerAnonymousId() {
        return this.partnerAnonymousId;
    }

    public final Map<String, Object> component4() {
        return this.properties;
    }

    public final Function1<SprigSurveyResult, Unit> component5() {
        return this.resultCallback;
    }

    public final Function0<Boolean> component6() {
        return this.shouldShowSurveyCallback;
    }

    public final Function1<SurveyState, Unit> component7() {
        return this.callback;
    }

    public final EventPayload copy(String event, String userId, String partnerAnonymousId, Map<String, ? extends Object> properties, Function1<? super SprigSurveyResult, Unit> resultCallback, Function0<Boolean> shouldShowSurveyCallback, Function1<? super SurveyState, Unit> callback) {
        event.getClass();
        return new EventPayload(event, userId, partnerAnonymousId, properties, resultCallback, shouldShowSurveyCallback, callback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventPayload)) {
            return false;
        }
        EventPayload eventPayload = (EventPayload) other;
        return Intrinsics.f(this.event, eventPayload.event) && Intrinsics.f(this.userId, eventPayload.userId) && Intrinsics.f(this.partnerAnonymousId, eventPayload.partnerAnonymousId) && Intrinsics.f(this.properties, eventPayload.properties) && Intrinsics.f(this.resultCallback, eventPayload.resultCallback) && Intrinsics.f(this.shouldShowSurveyCallback, eventPayload.shouldShowSurveyCallback) && Intrinsics.f(this.callback, eventPayload.callback);
    }

    public final Function1<SurveyState, Unit> getCallback() {
        return this.callback;
    }

    public final String getEvent() {
        return this.event;
    }

    public final String getPartnerAnonymousId() {
        return this.partnerAnonymousId;
    }

    public final Map<String, Object> getProperties() {
        return this.properties;
    }

    public final Function1<SprigSurveyResult, Unit> getResultCallback() {
        return this.resultCallback;
    }

    public final Function0<Boolean> getShouldShowSurveyCallback() {
        return this.shouldShowSurveyCallback;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = this.event.hashCode() * 31;
        String str = this.userId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.partnerAnonymousId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, ? extends Object> map = this.properties;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Function1<? super SprigSurveyResult, Unit> function1 = this.resultCallback;
        int iHashCode5 = (iHashCode4 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Boolean> function0 = this.shouldShowSurveyCallback;
        int iHashCode6 = (iHashCode5 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function1<? super SurveyState, Unit> function2 = this.callback;
        return iHashCode6 + (function2 != null ? function2.hashCode() : 0);
    }

    public final void setCallback(Function1<? super SurveyState, Unit> function1) {
        this.callback = function1;
    }

    public final void setEvent(String str) {
        str.getClass();
        this.event = str;
    }

    public final void setPartnerAnonymousId(String str) {
        this.partnerAnonymousId = str;
    }

    public final void setProperties(Map<String, ? extends Object> map) {
        this.properties = map;
    }

    public final void setResultCallback(Function1<? super SprigSurveyResult, Unit> function1) {
        this.resultCallback = function1;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public String toString() {
        String str = this.event;
        String str2 = this.userId;
        String str3 = this.partnerAnonymousId;
        Map<String, ? extends Object> map = this.properties;
        Function1<? super SprigSurveyResult, Unit> function1 = this.resultCallback;
        Function0<Boolean> function0 = this.shouldShowSurveyCallback;
        Function1<? super SurveyState, Unit> function2 = this.callback;
        StringBuilder sbW = rr4.w("EventPayload(event=", str, ", userId=", str2, ", partnerAnonymousId=");
        sbW.append(str3);
        sbW.append(", properties=");
        sbW.append(map);
        sbW.append(", resultCallback=");
        sbW.append(function1);
        sbW.append(", shouldShowSurveyCallback=");
        sbW.append(function0);
        sbW.append(", callback=");
        sbW.append(function2);
        sbW.append(")");
        return sbW.toString();
    }

    @v39
    public static /* synthetic */ void getCallback$annotations() {
    }

    public EventPayload(String str, String str2, String str3, Map<String, ? extends Object> map, Function1<? super SprigSurveyResult, Unit> function1, Function0<Boolean> function0, Function1<? super SurveyState, Unit> function2) {
        str.getClass();
        this.event = str;
        this.userId = str2;
        this.partnerAnonymousId = str3;
        this.properties = map;
        this.resultCallback = function1;
        this.shouldShowSurveyCallback = function0;
        this.callback = function2;
    }
}
