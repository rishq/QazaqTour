package com.userleap;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.q;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import defpackage.fk30;
import defpackage.lzw;
import defpackage.v39;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b!\ba\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0007\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00042\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bH&¢\u0006\u0004\b\u0019\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H&¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0006H&¢\u0006\u0004\b\"\u0010 J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H&¢\u0006\u0004\b+\u0010 J\u000f\u0010,\u001a\u00020\u0006H'¢\u0006\u0004\b,\u0010 J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0004H&¢\u0006\u0004\b.\u0010\u001aJ\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0004H&¢\u0006\u0004\b0\u0010\u001aJ\u0017\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0004H&¢\u0006\u0004\b2\u0010\u001aJ\u001f\u00105\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H&¢\u0006\u0004\b5\u00106J\u001f\u00105\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u000207H&¢\u0006\u0004\b5\u00108J\u001f\u00105\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u000209H&¢\u0006\u0004\b5\u0010:J#\u0010<\u001a\u00020\u00062\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH&¢\u0006\u0004\b<\u0010=J7\u0010<\u001a\u00020\u00062\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t2\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b<\u0010@J\u001d\u0010B\u001a\u00020\u00062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040AH&¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0004H&¢\u0006\u0004\bD\u0010\u001aJ\u000f\u0010E\u001a\u00020\u0006H&¢\u0006\u0004\bE\u0010 J\u001f\u0010J\u001a\u00020\u00062\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH&¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\u00062\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH&¢\u0006\u0004\bL\u0010KJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u0004H&¢\u0006\u0004\bN\u0010\u001aJ7\u0010P\u001a\u00020\u00062\u0006\u0010O\u001a\u00020\u00012\b\u0010>\u001a\u0004\u0018\u00010\u00042\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH&¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u00020\u00062\u0006\u0010S\u001a\u00020RH&¢\u0006\u0004\bT\u0010UJ\u0019\u0010W\u001a\u00020\u00062\b\u0010V\u001a\u0004\u0018\u000109H&¢\u0006\u0004\bW\u0010XJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\u001aJ-\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bH'¢\u0006\u0004\b\u0010\u0010\u001eJ7\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bH'¢\u0006\u0004\b\u0010\u0010ZJ+\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u0010\u0010[JA\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bH'¢\u0006\u0004\b\u0010\u0010\\J+\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\tH'¢\u0006\u0004\b\u0010\u0010^JA\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\t2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bH'¢\u0006\u0004\b\u0010\u0010_JM\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\u0014\u0010]\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bH'¢\u0006\u0004\b\u0010\u0010`JA\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00042\u0014\u0010]\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH'¢\u0006\u0004\b\u0010\u0010aJW\u0010\u0010\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00042\u0014\u0010]\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001bH'¢\u0006\u0004\b\u0010\u0010bJ\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000bH'¢\u0006\u0004\b\u0014\u0010cJ)\u0010\u0014\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u000bH'¢\u0006\u0004\b\u0014\u0010dJ3\u0010\u0014\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u000bH'¢\u0006\u0004\b\u0014\u0010eR\u0014\u0010h\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u001c\u0010m\u001a\u0002098&@&X¦\u000e¢\u0006\f\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0016\u0010p\u001a\u0004\u0018\u0001098&X¦\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0016\u0010r\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bq\u0010g¨\u0006s"}, d2 = {"Lcom/userleap/UserLeapInterface;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "environmentId", "", "configure", "(Landroid/content/Context;Ljava/lang/String;)V", "", "configuration", "Landroidx/fragment/app/q;", "fragmentActivity", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;Landroidx/fragment/app/q;)V", "Lcom/userleap/EventPayload;", "payload", "track", "(Lcom/userleap/EventPayload;)V", "Landroid/app/Activity;", "fromActivity", "trackAndPresent", "(Lcom/userleap/EventPayload;Landroid/app/Activity;)V", "presentSurvey", "(Landroid/app/Activity;)V", "surveyId", "presentSurveyWithId", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lcom/userleap/SurveyState;", "callback", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "dismissActiveSurvey", "()V", "pauseDisplayingSurveys", "unpauseDisplayingSurveys", "Lfk30;", "approvalBlock", "setSessionReplayApprovalBlock", "(Lfk30;)V", "Lcom/userleap/ReplaySessionRecordingFormat;", "format", "setReplaySessionRecordingFormat", "(Lcom/userleap/ReplaySessionRecordingFormat;)V", "turnOffSessionReplayCapture", "stopRecording", "identifier", "setUserIdentifier", "locale", "setLocale", "emailAddress", "setEmailAddress", Action.KEY_ATTRIBUTE, "value", "setVisitorAttribute", "(Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;Z)V", "", "(Ljava/lang/String;I)V", "attributes", "setVisitorAttributes", "(Ljava/util/Map;)V", "userId", "partnerAnonymousId", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "removeVisitorAttributes", "(Ljava/util/List;)V", "setPartnerAnonymousId", "logout", "Lcom/userleap/EventName;", "eventName", "Lcom/userleap/EventListener;", "listener", "addEventListener", "(Lcom/userleap/EventName;Lcom/userleap/EventListener;)V", "removeEventListener", "previewKey", "setPreviewKey", "optimizelySdk", "integrateOptimizely", "(Ljava/lang/Object;Ljava/lang/String;Ljava/util/Map;)V", "Llzw;", "style", "overrideUserInterfaceMode", "(Llzw;)V", "height", "setKeyboardHeightForSurveyPlacement", "(Ljava/lang/Integer;)V", "event", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "properties", "(Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;Landroidx/fragment/app/q;)V", "(Ljava/lang/String;Ljava/lang/String;Landroidx/fragment/app/q;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/fragment/app/q;)V", "getSdkVersion", "()Ljava/lang/String;", "sdkVersion", "getBottomSafeArea", "()I", "setBottomSafeArea", "(I)V", "bottomSafeArea", "getVisitorIdentifier", "()Ljava/lang/Integer;", "visitorIdentifier", "getVisitorIdentifierString", "visitorIdentifierString", "userleap_release"}, k = 1, mv = {1, 8, 0})
public interface UserLeapInterface {
    void addEventListener(EventName eventName, EventListener listener);

    void configure(Context context, String environmentId);

    void configure(Context context, String environmentId, Map<String, ? extends Object> configuration, q fragmentActivity);

    void dismissActiveSurvey();

    int getBottomSafeArea();

    String getSdkVersion();

    Integer getVisitorIdentifier();

    String getVisitorIdentifierString();

    void integrateOptimizely(Object optimizelySdk, String userId, Map<String, String> attributes);

    void logout();

    void overrideUserInterfaceMode(lzw style);

    void pauseDisplayingSurveys();

    void presentSurvey(Activity fromActivity);

    void presentSurveyWithId(String surveyId);

    void presentSurveyWithId(String surveyId, Function1<? super SurveyState, Unit> callback);

    void removeEventListener(EventName eventName, EventListener listener);

    void removeVisitorAttributes(List<String> attributes);

    void setBottomSafeArea(int i);

    void setEmailAddress(String emailAddress);

    void setKeyboardHeightForSurveyPlacement(Integer height);

    void setLocale(String locale);

    void setPartnerAnonymousId(String identifier);

    void setPreviewKey(String previewKey);

    void setReplaySessionRecordingFormat(ReplaySessionRecordingFormat format);

    void setSessionReplayApprovalBlock(fk30 approvalBlock);

    void setUserIdentifier(String identifier);

    void setVisitorAttribute(String key, int value);

    void setVisitorAttribute(String key, String value);

    void setVisitorAttribute(String key, boolean value);

    void setVisitorAttributes(Map<String, String> attributes);

    void setVisitorAttributes(Map<String, String> attributes, String userId, String partnerAnonymousId);

    @v39
    void stopRecording();

    void track(EventPayload payload);

    @v39
    void track(String event);

    @v39
    void track(String event, String userId, String partnerAnonymousId);

    @v39
    void track(String event, String userId, String partnerAnonymousId, Map<String, ? extends Object> properties);

    @v39
    void track(String event, String userId, String partnerAnonymousId, Map<String, ? extends Object> properties, Function1<? super SurveyState, Unit> callback);

    @v39
    void track(String event, String userId, String partnerAnonymousId, Function1<? super SurveyState, Unit> callback);

    @v39
    void track(String event, String userId, Map<String, ? extends Object> properties, Function1<? super SurveyState, Unit> callback);

    @v39
    void track(String event, String userId, Function1<? super SurveyState, Unit> callback);

    @v39
    void track(String event, Map<String, ? extends Object> properties);

    @v39
    void track(String event, Map<String, ? extends Object> properties, Function1<? super SurveyState, Unit> callback);

    @v39
    void track(String event, Function1<? super SurveyState, Unit> callback);

    void trackAndPresent(EventPayload payload, Activity fromActivity);

    @v39
    void trackAndPresent(String event, q fromActivity);

    @v39
    void trackAndPresent(String event, String userId, q fromActivity);

    @v39
    void trackAndPresent(String event, String userId, String partnerAnonymousId, q fromActivity);

    void turnOffSessionReplayCapture();

    void unpauseDisplayingSurveys();
}
