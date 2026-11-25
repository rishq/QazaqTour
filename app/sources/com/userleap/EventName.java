package com.userleap;

import defpackage.bya;
import defpackage.rr4;
import defpackage.v39;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, d2 = {"Lcom/userleap/EventName;", "", "<init>", "(Ljava/lang/String;I)V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "", "isLoggingEventType", "()Z", "Companion", "bya", "SDK_READY", "VISITOR_ID_UPDATED", "SURVEY_HEIGHT", "SURVEY_STATE_RETURNED", "SURVEY_RETURNED", "SURVEY_APPEARED", "QUESTION_ANSWERED", "SURVEY_CLOSE_REQUESTED", "SURVEY_WILL_CLOSE", "SURVEY_CLOSED", "SURVEY_COMPLETED", "SURVEY_DID_NOT_APPEAR", "REPLAY_CAPTURE", "DISPLAY_IN_APP_BROWSER", "REPLAY_CAPTURE_STARTED", "REPLAY_CAPTURE_STOPPED", "REPLAY_CAPTURE_COMPLETED", "REPLAY_RENDERING_COMPLETED", "REPLAY_UPLOAD_COMPLETED", "REPLAY_EVENTS_UPLOAD_COMPLETED", "LOGGING_EVENT", "REPLAY_EVENTS_UPLOADED_COMPLETED", "userleap_release"}, k = 1, mv = {1, 8, 0})
public class EventName {
    private final String value;
    public static final EventName SDK_READY = new EventName("SDK_READY", 0);
    public static final EventName VISITOR_ID_UPDATED = new EventName("VISITOR_ID_UPDATED", 1);
    public static final EventName SURVEY_HEIGHT = new EventName("SURVEY_HEIGHT", 2);
    public static final EventName SURVEY_STATE_RETURNED = new EventName("SURVEY_STATE_RETURNED", 3);
    public static final EventName SURVEY_RETURNED = new EventName("SURVEY_RETURNED", 4);
    public static final EventName SURVEY_APPEARED = new EventName("SURVEY_APPEARED", 5);
    public static final EventName QUESTION_ANSWERED = new EventName() { // from class: cya
        public final String b = "question.answered";

        @Override // com.userleap.EventName
        public final String getValue() {
            return this.b;
        }
    };
    public static final EventName SURVEY_CLOSE_REQUESTED = new EventName("SURVEY_CLOSE_REQUESTED", 7);
    public static final EventName SURVEY_WILL_CLOSE = new EventName("SURVEY_WILL_CLOSE", 8);
    public static final EventName SURVEY_CLOSED = new EventName("SURVEY_CLOSED", 9);
    public static final EventName SURVEY_COMPLETED = new EventName("SURVEY_COMPLETED", 10);
    public static final EventName SURVEY_DID_NOT_APPEAR = new EventName("SURVEY_DID_NOT_APPEAR", 11);
    public static final EventName REPLAY_CAPTURE = new EventName("REPLAY_CAPTURE", 12);
    public static final EventName DISPLAY_IN_APP_BROWSER = new EventName("DISPLAY_IN_APP_BROWSER", 13);
    public static final EventName REPLAY_CAPTURE_STARTED = new EventName("REPLAY_CAPTURE_STARTED", 14);
    public static final EventName REPLAY_CAPTURE_STOPPED = new EventName("REPLAY_CAPTURE_STOPPED", 15);
    public static final EventName REPLAY_CAPTURE_COMPLETED = new EventName("REPLAY_CAPTURE_COMPLETED", 16);
    public static final EventName REPLAY_RENDERING_COMPLETED = new EventName("REPLAY_RENDERING_COMPLETED", 17);
    public static final EventName REPLAY_UPLOAD_COMPLETED = new EventName("REPLAY_UPLOAD_COMPLETED", 18);
    public static final EventName REPLAY_EVENTS_UPLOAD_COMPLETED = new EventName("REPLAY_EVENTS_UPLOAD_COMPLETED", 19);
    public static final EventName LOGGING_EVENT = new EventName("LOGGING_EVENT", 20);

    @v39
    public static final EventName REPLAY_EVENTS_UPLOADED_COMPLETED = new EventName("REPLAY_EVENTS_UPLOADED_COMPLETED", 21);
    private static final /* synthetic */ EventName[] $VALUES = $values();
    public static final bya Companion = new bya();
    private static final Regex CAMEL_HUMP = new Regex("(?<=[a-z0-9])[A-Z]");

    private static final /* synthetic */ EventName[] $values() {
        return new EventName[]{SDK_READY, VISITOR_ID_UPDATED, SURVEY_HEIGHT, SURVEY_STATE_RETURNED, SURVEY_RETURNED, SURVEY_APPEARED, QUESTION_ANSWERED, SURVEY_CLOSE_REQUESTED, SURVEY_WILL_CLOSE, SURVEY_CLOSED, SURVEY_COMPLETED, SURVEY_DID_NOT_APPEAR, REPLAY_CAPTURE, DISPLAY_IN_APP_BROWSER, REPLAY_CAPTURE_STARTED, REPLAY_CAPTURE_STOPPED, REPLAY_CAPTURE_COMPLETED, REPLAY_RENDERING_COMPLETED, REPLAY_UPLOAD_COMPLETED, REPLAY_EVENTS_UPLOAD_COMPLETED, LOGGING_EVENT, REPLAY_EVENTS_UPLOADED_COMPLETED};
    }

    private EventName(String str, int i) {
        super(str, i);
        this.value = rr4.l("Sprig.UPDATES.", name());
    }

    public static EventName valueOf(String str) {
        return (EventName) Enum.valueOf(EventName.class, str);
    }

    public static EventName[] values() {
        return (EventName[]) $VALUES.clone();
    }

    public String getValue() {
        return this.value;
    }

    public boolean isLoggingEventType() {
        return this == LOGGING_EVENT;
    }

    public /* synthetic */ EventName(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }
}
