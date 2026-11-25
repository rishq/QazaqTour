package defpackage;

import android.util.Log;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class up6 {
    public final c78 a;
    public final rt60 b;

    public up6(c78 c78Var, lxc lxcVar) {
        this.a = c78Var;
        rt60 rt60Var = new rt60();
        rt60Var.c = null;
        rt60Var.d = null;
        rt60Var.b = lxcVar;
        this.b = rt60Var;
    }

    public final String a(String str) {
        String strSubstring;
        rt60 rt60Var = this.b;
        synchronized (rt60Var) {
            if (Objects.equals((String) rt60Var.c, str)) {
                return (String) rt60Var.d;
            }
            lxc lxcVar = (lxc) rt60Var.b;
            sp6 sp6Var = rt60.f;
            File file = new File((File) lxcVar.d, str);
            file.mkdirs();
            List listS = lxc.s(file.listFiles(sp6Var));
            if (listS.isEmpty()) {
                strSubstring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                strSubstring = ((File) Collections.min(listS, rt60.g)).getName().substring(4);
            }
            return strSubstring;
        }
    }

    public final void b(String str) {
        rt60 rt60Var = this.b;
        synchronized (rt60Var) {
            if (!Objects.equals((String) rt60Var.c, str)) {
                rt60.w((lxc) rt60Var.b, str, (String) rt60Var.d);
                rt60Var.c = str;
            }
        }
    }
}
