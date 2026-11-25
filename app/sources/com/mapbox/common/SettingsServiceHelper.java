package com.mapbox.common;

import android.content.SharedPreferences;
import ch.qos.logback.core.joran.action.Action;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.bindgen.None;
import defpackage.myh;
import defpackage.u;
import defpackage.xvh;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/mapbox/common/SettingsServiceHelper;", "", "()V", "Companion", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SettingsServiceHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String MAPBOX_PREFERENCES_NAME = "mapbox_settings";
    private static final xvh preferences$delegate;
    private static final ReentrantReadWriteLock.ReadLock readLock;
    private static final ReentrantReadWriteLock readWriteLock;
    private static final ReentrantReadWriteLock.WriteLock writeLock;

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        readWriteLock = reentrantReadWriteLock;
        readLock = reentrantReadWriteLock.readLock();
        writeLock = reentrantReadWriteLock.writeLock();
        preferences$delegate = myh.b(SettingsServiceHelper$Companion$preferences$2.INSTANCE);
    }

    public static final Expected<String, None> erase(String str) {
        return INSTANCE.erase(str);
    }

    public static final Expected<String, String> get(String str) {
        return INSTANCE.get(str);
    }

    public static final boolean has(String str) {
        return INSTANCE.has(str);
    }

    public static final Expected<String, List<String>> set(String str, String str2, boolean z) {
        return INSTANCE.set(str, str2, z);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u0003J;\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000f0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\bJ#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\bJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u001d\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\n \u0018*\u0004\u0018\u00010 0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010'\u001a\n \u0018*\u0004\u0018\u00010&0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/mapbox/common/SettingsServiceHelper$Companion;", "", "<init>", "()V", "", Action.KEY_ATTRIBUTE, "Lcom/mapbox/bindgen/Expected;", "getInternal", "(Ljava/lang/String;)Lcom/mapbox/bindgen/Expected;", "", "clear$common_release", "clear", "value", "", "allowOverwrite", "", "set", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/mapbox/bindgen/Expected;", "get", "Lcom/mapbox/bindgen/None;", "erase", "has", "(Ljava/lang/String;)Z", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "preferences$delegate", "Lxvh;", "getPreferences", "()Landroid/content/SharedPreferences;", "preferences", "MAPBOX_PREFERENCES_NAME", "Ljava/lang/String;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;", "readLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "readWriteLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;", "writeLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Expected<String, String> getInternal(String key) {
            try {
                String string = getPreferences().getString(key, null);
                Expected<String, String> expectedCreateValue = string != null ? ExpectedFactory.createValue(string) : null;
                if (expectedCreateValue != null) {
                    return expectedCreateValue;
                }
                Expected<String, String> expectedCreateError = ExpectedFactory.createError("Key is not found");
                expectedCreateError.getClass();
                return expectedCreateError;
            } catch (ClassCastException e) {
                StringBuilder sbU = u.u("Unable to get a value for ", key, ": ");
                sbU.append(e.getMessage());
                String string2 = sbU.toString();
                Log.error(string2, "settings");
                Expected<String, String> expectedCreateError2 = ExpectedFactory.createError(string2);
                expectedCreateError2.getClass();
                return expectedCreateError2;
            } catch (Exception e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                Expected<String, String> expectedCreateError3 = ExpectedFactory.createError(message);
                expectedCreateError3.getClass();
                return expectedCreateError3;
            }
        }

        private final SharedPreferences getPreferences() {
            return (SharedPreferences) SettingsServiceHelper.preferences$delegate.getValue();
        }

        public final void clear$common_release() {
            SettingsServiceHelper.writeLock.lock();
            try {
                SharedPreferences.Editor editorEdit = getPreferences().edit();
                editorEdit.clear();
                editorEdit.apply();
            } finally {
                SettingsServiceHelper.writeLock.unlock();
            }
        }

        public final Expected<String, None> erase(String key) {
            Expected<String, None> expectedCreateError;
            key.getClass();
            SettingsServiceHelper.writeLock.lock();
            try {
                try {
                    SharedPreferences.Editor editorEdit = getPreferences().edit();
                    editorEdit.remove(key);
                    editorEdit.apply();
                    expectedCreateError = ExpectedFactory.createNone();
                    expectedCreateError.getClass();
                } catch (Exception e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Unknown error";
                    }
                    expectedCreateError = ExpectedFactory.createError(message);
                    expectedCreateError.getClass();
                }
                return expectedCreateError;
            } finally {
                SettingsServiceHelper.writeLock.unlock();
            }
        }

        public final Expected<String, String> get(String key) {
            key.getClass();
            SettingsServiceHelper.readLock.lock();
            try {
                return getInternal(key);
            } finally {
                SettingsServiceHelper.readLock.unlock();
            }
        }

        public final boolean has(String key) {
            key.getClass();
            SettingsServiceHelper.readLock.lock();
            try {
                return getPreferences().contains(key);
            } catch (Exception unused) {
                return false;
            } finally {
                SettingsServiceHelper.readLock.unlock();
            }
        }

        public final Expected<String, List<String>> set(String key, String value, boolean allowOverwrite) {
            Expected<String, List<String>> expectedCreateError;
            key.getClass();
            value.getClass();
            SettingsServiceHelper.writeLock.lock();
            try {
                Expected<String, String> internal = getInternal(key);
                if (internal.isError() && !Intrinsics.f(internal.getError(), "Key is not found")) {
                    String error = internal.getError();
                    error.getClass();
                    expectedCreateError = ExpectedFactory.createError(error);
                    expectedCreateError.getClass();
                } else if (internal.isValue() && Intrinsics.f(internal.getValue(), value)) {
                    expectedCreateError = ExpectedFactory.createValue(kotlin.collections.a.c(value));
                    expectedCreateError.getClass();
                } else {
                    String value2 = internal.isValue() ? internal.getValue() : null;
                    if (allowOverwrite || internal.isError()) {
                        try {
                            SharedPreferences.Editor editorEdit = getPreferences().edit();
                            editorEdit.putString(key, value);
                            editorEdit.apply();
                        } catch (Exception e) {
                            String message = e.getMessage();
                            if (message == null) {
                                message = "Unknown error";
                            }
                            expectedCreateError = ExpectedFactory.createError(message);
                            expectedCreateError.getClass();
                        }
                    }
                    expectedCreateError = ExpectedFactory.createValue(kotlin.collections.a.c(value2));
                    expectedCreateError.getClass();
                }
                SettingsServiceHelper.writeLock.unlock();
                return expectedCreateError;
            } catch (Throwable th) {
                SettingsServiceHelper.writeLock.unlock();
                throw th;
            }
        }

        private Companion() {
        }
    }
}
