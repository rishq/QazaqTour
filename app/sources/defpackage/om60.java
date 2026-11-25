package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class om60 implements zrx {
    public /* synthetic */ Context b;

    @Override // defpackage.zrx
    public final Object get() {
        zao zaoVar;
        zao zaoVarA;
        Context contextCreateDeviceProtectedStorageContext = this.b;
        zao zaoVar2 = cm60.a;
        if (zaoVar2 != null) {
            return zaoVar2;
        }
        synchronized (cm60.class) {
            try {
                zaoVar = cm60.a;
                if (zaoVar == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    j52 j52Var = im60.a;
                    if ((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys"))) {
                        if (!contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                            contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                        }
                        zaoVarA = rv50.a(contextCreateDeviceProtectedStorageContext);
                    } else {
                        zaoVarA = u0.b;
                    }
                    zaoVar = zaoVarA;
                    cm60.a = zaoVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zaoVar;
    }
}
