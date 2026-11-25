package com.braze.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import com.braze.Braze;
import com.braze.IBrazeDeeplinkHandler;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.models.push.BrazeNotificationPayload;
import com.braze.support.BrazeLogger;
import com.braze.support.IntentUtils;
import com.braze.ui.BrazeDeeplinkHandler;
import defpackage.d8n;
import defpackage.jzs;
import defpackage.u;
import defpackage.unh;
import defpackage.z7n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/braze/push/BrazeNotificationActionUtils;", "", "<init>", "()V", "Ld8n;", "notificationBuilder", "Lcom/braze/models/push/BrazeNotificationPayload;", "payload", "", "addNotificationActions", "(Ld8n;Lcom/braze/models/push/BrazeNotificationPayload;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "handleNotificationActionClicked", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/braze/models/push/BrazeNotificationPayload$ActionButton;", "actionButton", "addNotificationAction", "(Ld8n;Lcom/braze/models/push/BrazeNotificationPayload;Lcom/braze/models/push/BrazeNotificationPayload$ActionButton;)V", "", "actionType", "logNotificationActionClicked", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;)V", "android-sdk-ui_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BrazeNotificationActionUtils {
    public static final BrazeNotificationActionUtils INSTANCE = new BrazeNotificationActionUtils();

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$addNotificationAction$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass2 extends unh implements Function0<String> {
        final /* synthetic */ String $actionType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str) {
            super(0);
            this.$actionType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Adding notification action with type: " + this.$actionType + "Setting intent class to notification receiver: " + BrazeNotificationUtils.getNotificationReceiverClass();
        }
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$addNotificationAction$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass3 extends unh implements Function0<String> {
        final /* synthetic */ String $actionType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str) {
            super(0);
            this.$actionType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return u.p(new StringBuilder("Adding notification action with type: "), this.$actionType, " Setting intent class to trampoline activity");
        }
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$addNotificationAction$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass4 extends unh implements Function0<String> {
        final /* synthetic */ Bundle $actionExtras;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Bundle bundle) {
            super(0);
            this.$actionExtras = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Added action with bundle: " + this.$actionExtras;
        }
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$addNotificationActions$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class C01173 extends unh implements Function0<String> {
        final /* synthetic */ BrazeNotificationPayload.ActionButton $actionButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01173(BrazeNotificationPayload.ActionButton actionButton) {
            super(0);
            this.$actionButton = actionButton;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Adding action button: " + this.$actionButton;
        }
    }

    private BrazeNotificationActionUtils() {
    }

    public static final void addNotificationActions(d8n notificationBuilder, BrazeNotificationPayload payload) {
        notificationBuilder.getClass();
        payload.getClass();
        if (payload.getContext() == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, C01151.INSTANCE, 3, (Object) null);
            return;
        }
        List<BrazeNotificationPayload.ActionButton> actionButtons = payload.getActionButtons();
        if (actionButtons.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, C01162.INSTANCE, 3, (Object) null);
            return;
        }
        for (BrazeNotificationPayload.ActionButton actionButton : actionButtons) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeNotificationActionUtils brazeNotificationActionUtils = INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, brazeNotificationActionUtils, BrazeLogger.Priority.V, (Throwable) null, new C01173(actionButton), 2, (Object) null);
            brazeNotificationActionUtils.addNotificationAction(notificationBuilder, payload, actionButton);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0091 A[Catch: Exception -> 0x00cf, TryCatch #0 {Exception -> 0x00cf, blocks: (B:3:0x000a, B:5:0x0012, B:8:0x001a, B:10:0x0028, B:18:0x003f, B:29:0x005c, B:32:0x0067, B:34:0x006d, B:36:0x0074, B:38:0x0081, B:40:0x0087, B:42:0x0094, B:44:0x00a2, B:46:0x00a6, B:41:0x0091, B:21:0x0048, B:24:0x0051, B:26:0x0055, B:48:0x00b3, B:50:0x00c0), top: B:55:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2 A[Catch: Exception -> 0x00cf, TryCatch #0 {Exception -> 0x00cf, blocks: (B:3:0x000a, B:5:0x0012, B:8:0x001a, B:10:0x0028, B:18:0x003f, B:29:0x005c, B:32:0x0067, B:34:0x006d, B:36:0x0074, B:38:0x0081, B:40:0x0087, B:42:0x0094, B:44:0x00a2, B:46:0x00a6, B:41:0x0091, B:21:0x0048, B:24:0x0051, B:26:0x0055, B:48:0x00b3, B:50:0x00c0), top: B:55:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6 A[Catch: Exception -> 0x00cf, TryCatch #0 {Exception -> 0x00cf, blocks: (B:3:0x000a, B:5:0x0012, B:8:0x001a, B:10:0x0028, B:18:0x003f, B:29:0x005c, B:32:0x0067, B:34:0x006d, B:36:0x0074, B:38:0x0081, B:40:0x0087, B:42:0x0094, B:44:0x00a2, B:46:0x00a6, B:41:0x0091, B:21:0x0048, B:24:0x0051, B:26:0x0055, B:48:0x00b3, B:50:0x00c0), top: B:55:0x000a }] */
    public static final void handleNotificationActionClicked(Context context, Intent intent) {
        Bundle extras;
        context.getClass();
        intent.getClass();
        try {
            String stringExtra = intent.getStringExtra("braze_action_type");
            if (stringExtra != null && !StringsKt.T(stringExtra)) {
                int intExtra = intent.getIntExtra("nid", -1);
                BrazeNotificationActionUtils brazeNotificationActionUtils = INSTANCE;
                brazeNotificationActionUtils.logNotificationActionClicked(context, intent, stringExtra);
                if (stringExtra != null) {
                    int iHashCode = stringExtra.hashCode();
                    if (iHashCode == -1424488370) {
                        if (!stringExtra.equals("ab_uri")) {
                        }
                        BrazeNotificationUtils.cancelNotification(context, intExtra);
                        if (stringExtra.equals("ab_uri")) {
                            intent.removeExtra("uri");
                        } else {
                            intent.removeExtra("uri");
                        }
                        BrazeNotificationUtils.sendNotificationOpenedBroadcast(context, intent);
                        if (new BrazeConfigurationProvider(context).getDoesHandlePushDeepLinksAutomatically()) {
                            BrazeNotificationUtils.routeUserWithNotificationOpenedIntent(context, intent);
                            return;
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, brazeNotificationActionUtils, BrazeLogger.Priority.I, (Throwable) null, C01192.INSTANCE, 2, (Object) null);
                            return;
                        }
                    }
                    if (iHashCode != -1209677674) {
                        if (iHashCode == -1209647192 && stringExtra.equals("ab_open")) {
                            BrazeNotificationUtils.cancelNotification(context, intExtra);
                            if (stringExtra.equals("ab_uri") || (extras = intent.getExtras()) == null || !extras.containsKey("braze_action_uri")) {
                                intent.removeExtra("uri");
                            } else {
                                intent.putExtra("uri", intent.getStringExtra("braze_action_uri"));
                                Bundle extras2 = intent.getExtras();
                                if (extras2 != null && extras2.containsKey("braze_action_use_webview")) {
                                    intent.putExtra("ab_use_webview", intent.getStringExtra("braze_action_use_webview"));
                                }
                            }
                            BrazeNotificationUtils.sendNotificationOpenedBroadcast(context, intent);
                            if (new BrazeConfigurationProvider(context).getDoesHandlePushDeepLinksAutomatically()) {
                                BrazeNotificationUtils.routeUserWithNotificationOpenedIntent(context, intent);
                                return;
                            } else {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, brazeNotificationActionUtils, BrazeLogger.Priority.I, (Throwable) null, C01192.INSTANCE, 2, (Object) null);
                                return;
                            }
                        }
                    } else if (stringExtra.equals("ab_none")) {
                        BrazeNotificationUtils.cancelNotification(context, intExtra);
                        return;
                    }
                }
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, brazeNotificationActionUtils, BrazeLogger.Priority.W, (Throwable) null, C01203.INSTANCE, 2, (Object) null);
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, INSTANCE, BrazeLogger.Priority.W, (Throwable) null, C01181.INSTANCE, 2, (Object) null);
        } catch (Exception e) {
            BrazeLogger.INSTANCE.brazelog(INSTANCE, BrazeLogger.Priority.E, e, C01214.INSTANCE);
        }
    }

    public final void addNotificationAction(d8n notificationBuilder, BrazeNotificationPayload payload, BrazeNotificationPayload.ActionButton actionButton) {
        BrazeLogger brazeLogger;
        BrazeLogger.Priority priority;
        PendingIntent activity;
        notificationBuilder.getClass();
        payload.getClass();
        actionButton.getClass();
        Context context = payload.getContext();
        if (context == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, AnonymousClass1.INSTANCE, 3, (Object) null);
            return;
        }
        Bundle bundle = new Bundle(payload.getNotificationExtras());
        actionButton.putIntoBundle(bundle);
        String type = actionButton.getType();
        int immutablePendingIntentFlags = 134217728 | IntentUtils.getImmutablePendingIntentFlags();
        if ("ab_none".equals(type)) {
            brazeLogger = BrazeLogger.INSTANCE;
            priority = BrazeLogger.Priority.V;
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, new AnonymousClass2(type), 2, (Object) null);
            Intent intent = new Intent("com.braze.action.BRAZE_ACTION_CLICKED").setClass(context, BrazeNotificationUtils.getNotificationReceiverClass());
            intent.getClass();
            intent.putExtras(bundle);
            activity = PendingIntent.getBroadcast(context, IntentUtils.getRequestCode(), intent, immutablePendingIntentFlags);
            activity.getClass();
        } else {
            brazeLogger = BrazeLogger.INSTANCE;
            priority = BrazeLogger.Priority.V;
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, new AnonymousClass3(type), 2, (Object) null);
            Intent intent2 = new Intent("com.braze.action.BRAZE_ACTION_CLICKED").setClass(context, NotificationTrampolineActivity.class);
            intent2.getClass();
            intent2.setFlags(intent2.getFlags() | BrazeDeeplinkHandler.INSTANCE.getInstance().getIntentFlags(IBrazeDeeplinkHandler.IntentFlagPurpose.NOTIFICATION_ACTION_WITH_DEEPLINK));
            intent2.putExtras(bundle);
            activity = PendingIntent.getActivity(context, IntentUtils.getRequestCode(), intent2, immutablePendingIntentFlags);
            activity.getClass();
        }
        PendingIntent pendingIntent = activity;
        String text = actionButton.getText();
        Bundle bundle2 = new Bundle();
        CharSequence charSequenceE = d8n.e(text);
        bundle2.putAll(new Bundle(bundle));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
        }
        notificationBuilder.b(new z7n(null, charSequenceE, pendingIntent, bundle2, arrayList2.isEmpty() ? null : (jzs[]) arrayList2.toArray(new jzs[arrayList2.size()])));
        BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, new AnonymousClass4(bundle), 2, (Object) null);
    }

    public final void logNotificationActionClicked(Context context, Intent intent, String actionType) {
        context.getClass();
        intent.getClass();
        Braze.INSTANCE.getInstance(context).logPushNotificationActionClicked(intent.getStringExtra("cid"), intent.getStringExtra("braze_action_id"), actionType);
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$addNotificationAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function0<String> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Cannot add notification action with null context from payload";
        }
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$addNotificationActions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class C01151 extends unh implements Function0<String> {
        public static final C01151 INSTANCE = new C01151();

        public C01151() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Context cannot be null when adding notification buttons.";
        }
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$addNotificationActions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class C01162 extends unh implements Function0<String> {
        public static final C01162 INSTANCE = new C01162();

        public C01162() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "No action buttons present. Not adding notification actions";
        }
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$handleNotificationActionClicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class C01181 extends unh implements Function0<String> {
        public static final C01181 INSTANCE = new C01181();

        public C01181() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Notification action button type was blank or null. Doing nothing.";
        }
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$handleNotificationActionClicked$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class C01192 extends unh implements Function0<String> {
        public static final C01192 INSTANCE = new C01192();

        public C01192() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Not handling deep links automatically, skipping deep link handling";
        }
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$handleNotificationActionClicked$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class C01203 extends unh implements Function0<String> {
        public static final C01203 INSTANCE = new C01203();

        public C01203() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Unknown notification action button clicked. Doing nothing.";
        }
    }

    /* JADX INFO: renamed from: com.braze.push.BrazeNotificationActionUtils$handleNotificationActionClicked$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class C01214 extends unh implements Function0<String> {
        public static final C01214 INSTANCE = new C01214();

        public C01214() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Caught exception while handling notification action button click.";
        }
    }
}
