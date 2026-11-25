package com.braze.configuration;

import android.content.Context;
import android.content.SharedPreferences;
import bo.p000app.v0;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.braze.enums.BrazeSdkMetadata;
import com.braze.support.BrazeLogger;
import defpackage.unh;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\"\n\u0002\u0010#\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u0014\u001a\u00020\n\"\u0010\b\u0000\u0010\u0011*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010$2\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010H\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b+\u0010,J5\u0010.\u001a\u00020\n\"\u0010\b\u0000\u0010\u0011*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010\u001bJ\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u0010\u001bR\u0017\u00103\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R$\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/braze/configuration/RuntimeAppConfigurationProvider;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", Action.KEY_ATTRIBUTE, "", "value", "", "putInt", "(Ljava/lang/String;Ljava/lang/Integer;)V", "", "putBoolean", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "", "T", "Ljava/util/EnumSet;", "enumSet", "putEnumSet", "(Ljava/util/EnumSet;Ljava/lang/String;)V", "Lcom/braze/configuration/BrazeConfig;", "config", "setConfiguration", "(Lcom/braze/configuration/BrazeConfig;)V", "clearAllConfigurationValues", "()V", "defaultValue", "getStringValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getIntValue", "(Ljava/lang/String;I)I", "getBooleanValue", "(Ljava/lang/String;Z)Z", "", "", "getStringSetValue", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "containsKey", "(Ljava/lang/String;)Z", "putEnumAsString", "(Ljava/lang/String;Ljava/lang/Enum;)V", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "updateValue", "updateEnumSetData", "(Ljava/lang/String;Ljava/util/EnumSet;)V", "startEdit", "applyEdit", "Landroid/content/SharedPreferences;", "storageMap", "Landroid/content/SharedPreferences;", "getStorageMap", "()Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences$Editor;", "editor", "Landroid/content/SharedPreferences$Editor;", "getEditor", "()Landroid/content/SharedPreferences$Editor;", "setEditor", "(Landroid/content/SharedPreferences$Editor;)V", "Companion", "a", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class RuntimeAppConfigurationProvider {
    private SharedPreferences.Editor editor;
    private final SharedPreferences storageMap;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class b extends unh implements Function0<String> {
        public static final b b = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Clearing Braze Override configuration cache";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    public static final class c extends unh implements Function0<String> {
        final /* synthetic */ BrazeConfig b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BrazeConfig brazeConfig) {
            super(0);
            this.b = brazeConfig;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Setting Braze Override configuration with config: " + this.b;
        }
    }

    public RuntimeAppConfigurationProvider(Context context) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.override.configuration.cache", 0);
        sharedPreferences.getClass();
        this.storageMap = sharedPreferences;
    }

    private final void putBoolean(String key, Boolean value) {
        if (value != null) {
            boolean zBooleanValue = value.booleanValue();
            SharedPreferences.Editor editor = this.editor;
            if (editor != null) {
                editor.putBoolean(key, zBooleanValue);
            }
        }
    }

    private final <T extends Enum<T>> void putEnumSet(EnumSet<T> enumSet, String key) {
        if (enumSet == null) {
            return;
        }
        Set<String> setA = v0.a(enumSet);
        SharedPreferences.Editor editor = this.editor;
        if (editor != null) {
            editor.putStringSet(key, setA);
        }
    }

    private final void putInt(String key, Integer value) {
        if (value != null) {
            int iIntValue = value.intValue();
            SharedPreferences.Editor editor = this.editor;
            if (editor != null) {
                editor.putInt(key, iIntValue);
            }
        }
    }

    public final void applyEdit() {
        SharedPreferences.Editor editor = this.editor;
        if (editor != null) {
            editor.apply();
        }
    }

    public final void clearAllConfigurationValues() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
        this.storageMap.edit().clear().apply();
    }

    public final boolean containsKey(String key) {
        key.getClass();
        return this.storageMap.contains(key);
    }

    public final boolean getBooleanValue(String key, boolean defaultValue) {
        key.getClass();
        return this.storageMap.getBoolean(key, defaultValue);
    }

    public final int getIntValue(String key, int defaultValue) {
        key.getClass();
        return this.storageMap.getInt(key, defaultValue);
    }

    public final Set<String> getStringSetValue(String key, Set<String> defaultValue) {
        key.getClass();
        return this.storageMap.getStringSet(key, defaultValue);
    }

    public final String getStringValue(String key, String defaultValue) {
        key.getClass();
        return this.storageMap.getString(key, defaultValue);
    }

    public final void putEnumAsString(String key, Enum<?> value) {
        key.getClass();
        if (value != null) {
            putString(key, value.toString());
        }
    }

    public final void putString(String key, String value) {
        SharedPreferences.Editor editor;
        key.getClass();
        if (value == null || (editor = this.editor) == null) {
            return;
        }
        editor.putString(key, value);
    }

    public final void setConfiguration(BrazeConfig config) {
        config.getClass();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, new c(config), 2, (Object) null);
        startEdit();
        putString(BrazeConfigurationProvider.b.API_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.apiKey);
        putString(BrazeConfigurationProvider.b.SERVER_TARGET_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.serverTarget);
        putEnumAsString(BrazeConfigurationProvider.b.SDK_FLAVOR.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.sdkFlavor);
        putBoolean(BrazeConfigurationProvider.b.NEWSFEED_UNREAD_VISUAL_INDICATOR_ON.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isNewsFeedVisualIndicatorOn);
        putString(BrazeConfigurationProvider.b.CUSTOM_ENDPOINT.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.customEndpoint);
        putString(BrazeConfigurationProvider.b.SMALL_NOTIFICATION_ICON_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.smallNotificationIcon);
        putString(BrazeConfigurationProvider.b.LARGE_NOTIFICATION_ICON_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.largeNotificationIcon);
        putInt(BrazeConfigurationProvider.b.SESSION_TIMEOUT_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.sessionTimeout);
        putInt(BrazeConfigurationProvider.b.DEFAULT_NOTIFICATION_ACCENT_COLOR_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.defaultNotificationAccentColor);
        putInt(BrazeConfigurationProvider.b.TRIGGER_ACTION_MINIMUM_TIME_INTERVAL_KEY_SECONDS.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.triggerActionMinimumTimeIntervalSeconds);
        putBoolean(BrazeConfigurationProvider.b.ADM_MESSAGING_REGISTRATION_ENABLED_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isAdmMessagingRegistrationEnabled);
        putBoolean(BrazeConfigurationProvider.b.HANDLE_PUSH_DEEP_LINKS_AUTOMATICALLY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.willHandlePushDeepLinksAutomatically);
        putBoolean(BrazeConfigurationProvider.b.ENABLE_LOCATION_COLLECTION_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isLocationCollectionEnabled);
        putInt(BrazeConfigurationProvider.b.DATA_SYNC_BAD_NETWORK_INTERVAL_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.badNetworkInterval);
        putInt(BrazeConfigurationProvider.b.DATA_SYNC_GOOD_NETWORK_INTERVAL_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.goodNetworkInterval);
        putInt(BrazeConfigurationProvider.b.DATA_SYNC_GREAT_NETWORK_INTERVAL_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.greatNetworkInterval);
        putString(BrazeConfigurationProvider.b.DEFAULT_NOTIFICATION_CHANNEL_NAME.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.defaultNotificationChannelName);
        putString(BrazeConfigurationProvider.b.DEFAULT_NOTIFICATION_CHANNEL_DESCRIPTION.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.defaultNotificationChannelDescription);
        putBoolean(BrazeConfigurationProvider.b.PUSH_DEEP_LINK_BACK_STACK_ACTIVITY_ENABLED_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isPushDeepLinkBackStackActivityEnabled);
        putString(BrazeConfigurationProvider.b.PUSH_DEEP_LINK_BACK_STACK_ACTIVITY_CLASS_NAME_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.pushDeepLinkBackStackActivityClassName);
        putBoolean(BrazeConfigurationProvider.b.SESSION_START_BASED_TIMEOUT_ENABLED_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isSessionStartBasedTimeoutEnabled);
        putBoolean(BrazeConfigurationProvider.b.FIREBASE_CLOUD_MESSAGING_REGISTRATION_ENABLED_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isFirebaseCloudMessagingRegistrationEnabled);
        putString(BrazeConfigurationProvider.b.FIREBASE_CLOUD_MESSAGING_SENDER_ID_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.firebaseCloudMessagingSenderIdKey);
        putBoolean(BrazeConfigurationProvider.b.CONTENT_CARDS_UNREAD_VISUAL_INDICATOR_ENABLED.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isContentCardsUnreadVisualIndicatorEnabled);
        putBoolean(BrazeConfigurationProvider.b.DEVICE_OBJECT_ALLOWLISTING_ENABLED_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isDeviceObjectAllowlistEnabled);
        putBoolean(BrazeConfigurationProvider.b.IN_APP_MESSAGE_ACCESSIBILITY_EXCLUSIVE_MODE_ENABLED.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isInAppMessageAccessibilityExclusiveModeEnabled);
        putBoolean(BrazeConfigurationProvider.b.PUSH_WAKE_SCREEN_FOR_NOTIFICATION_ENABLED.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isPushWakeScreenForNotificationEnabled);
        putBoolean(BrazeConfigurationProvider.b.PUSH_NOTIFICATION_HTML_RENDERING_ENABLED.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isPushHtmlRenderingEnabled);
        putBoolean(BrazeConfigurationProvider.b.DOES_PUSH_STORY_DISMISS_ON_CLICK.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.doesPushStoryDismissOnClick);
        putBoolean(BrazeConfigurationProvider.b.GEOFENCES_ENABLED.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.areGeofencesEnabled);
        putBoolean(BrazeConfigurationProvider.b.IN_APP_MESSAGE_PUSH_TEST_EAGER_DISPLAY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isInAppMessageTestPushEagerDisplayEnabled);
        putString(BrazeConfigurationProvider.b.CUSTOM_HTML_WEBVIEW_ACTIVITY_CLASS_NAME_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.customHtmlWebViewActivityClassName);
        putBoolean(BrazeConfigurationProvider.b.GEOFENCES_AUTOMATIC_REQUESTS_ENABLED_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.areAutomaticGeofenceRequestsEnabled);
        putInt(BrazeConfigurationProvider.b.IN_APP_MESSAGE_WEBVIEW_CLIENT_MAX_ONPAGEFINISHED_WAIT_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.inAppMessageWebViewClientMaxOnPageFinishedWaitMs);
        putBoolean(BrazeConfigurationProvider.b.FIREBASE_MESSAGING_SERVICE_AUTOMATICALLY_REGISTER_ON_NEW_TOKEN_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isFirebaseMessagingServiceOnNewTokenRegistrationEnabled);
        putBoolean(BrazeConfigurationProvider.b.SDK_AUTH_ENABLED.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isSdkAuthEnabled);
        putBoolean(BrazeConfigurationProvider.b.REQUIRE_TOUCH_MODE_FOR_HTML_IAMS_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isTouchModeRequiredForHtmlInAppMessages);
        putBoolean(BrazeConfigurationProvider.b.HTML_IN_APP_MESSAGE_APPLY_WINDOW_INSETS.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), config.isHtmlInAppMessageApplyWindowInsetsEnabled);
        putEnumSet(config.deviceObjectAllowlist, BrazeConfigurationProvider.b.DEVICE_OBJECT_ALLOWLIST_VALUE.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String());
        putEnumSet(config.customLocationProviderNames, BrazeConfigurationProvider.b.CUSTOM_LOCATION_PROVIDERS_LIST_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String());
        EnumSet<BrazeSdkMetadata> enumSet = config.brazeSdkMetadata;
        if (enumSet != null) {
            updateEnumSetData(BrazeConfigurationProvider.b.SDK_METADATA_PUBLIC_KEY.getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String(), enumSet);
        }
        applyEdit();
    }

    public final void startEdit() {
        this.editor = this.storageMap.edit();
    }

    public final <T extends Enum<T>> void updateEnumSetData(String key, EnumSet<T> updateValue) {
        key.getClass();
        updateValue.getClass();
        Set<String> stringSetValue = getStringSetValue(key, new HashSet());
        if (stringSetValue != null) {
            stringSetValue.addAll(v0.a(updateValue));
        }
        this.storageMap.edit().putStringSet(key, stringSetValue).apply();
    }
}
