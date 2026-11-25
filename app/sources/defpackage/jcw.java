package defpackage;

import com.typesafe.config.ConfigException;
import com.typesafe.config.a;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jcw implements y1e {
    public final y1e b;

    public jcw(y1e y1eVar) {
        this.b = y1eVar;
    }

    public static ms5 a(icw icwVar, String str, lp3 lp3Var) {
        boolean z;
        boolean z2 = lp3Var.b;
        if (str.endsWith(".conf") || str.endsWith(".json") || str.endsWith(".properties")) {
            yop yopVar = (yop) icwVar.j(str, lp3Var);
            return yopVar.h(yopVar.b.s(z2));
        }
        os5 os5VarJ = icwVar.j(str.concat(".conf"), lp3Var);
        os5 os5VarJ2 = icwVar.j(str.concat(".json"), lp3Var);
        os5 os5VarJ3 = icwVar.j(str.concat(".properties"), lp3Var);
        ArrayList arrayList = new ArrayList();
        et5 et5Var = (et5) lp3Var.c;
        ms5 ms5VarZ = ccw.Z(ecw.f(str));
        boolean z3 = true;
        if (et5Var == null || et5Var == et5.CONF) {
            try {
                ms5VarZ = ((yop) os5VarJ).h(((yop) os5VarJ).b.s(false).w(et5.CONF));
                z = true;
            } catch (ConfigException.IO e) {
                arrayList.add(e);
                z = false;
            }
        } else {
            z = false;
        }
        if (et5Var == null || et5Var == et5.JSON) {
            try {
                ms5VarZ = ms5VarZ.f(((yop) os5VarJ2).h(((yop) os5VarJ2).b.s(false).w(et5.JSON)));
                z = true;
            } catch (ConfigException.IO e2) {
                arrayList.add(e2);
            }
        }
        if (et5Var == null || et5Var == et5.PROPERTIES) {
            try {
                ms5VarZ = ms5VarZ.f(((yop) os5VarJ3).h(((yop) os5VarJ3).b.s(false).w(et5.PROPERTIES)));
            } catch (ConfigException.IO e3) {
                arrayList.add(e3);
                z3 = z;
            }
        } else {
            z3 = z;
        }
        if (z2 || z3) {
            if (!z3 && qr5.f()) {
                qr5.e("Did not find '" + str + "' with any extension (.conf, .json, .properties); but '" + str + "' is allowed to be missing. Exceptions from load attempts should have been logged above.");
            }
            return ms5VarZ;
        }
        if (qr5.f()) {
            qr5.e("Did not find '" + str + "' with any extension (.conf, .json, .properties); exceptions should have been logged above.");
        }
        if (arrayList.isEmpty()) {
            yll.n("should not be reached: nothing found but no exceptions thrown", null);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((Throwable) it.next()).getMessage());
            sb.append(", ");
        }
        sb.setLength(sb.length() - 2);
        throw new ConfigException.IO(ecw.f(str), sb.toString(), (Throwable) arrayList.get(0));
    }

    @Override // defpackage.y1e
    public final ms5 e(unm unmVar, String str) {
        e2 e2Var = a.a(str, (lp3) unmVar.d).b;
        y1e y1eVar = this.b;
        return y1eVar != null ? e2Var.f(y1eVar.e(unmVar, str)) : e2Var;
    }

    @Override // defpackage.y1e
    public final ms5 j(unm unmVar, String str) {
        URL url;
        lp3 lp3Var = (lp3) unmVar.d;
        try {
            url = new URL(str);
        } catch (MalformedURLException unused) {
            url = null;
        }
        ms5 ms5VarA = url != null ? yop.f(url, lp3Var).g().c.b : a(new ymg((Object) unmVar, (byte) 23), str, lp3Var);
        y1e y1eVar = this.b;
        return y1eVar != null ? ms5VarA.f(y1eVar.j(unmVar, str)) : ms5VarA;
    }

    @Override // defpackage.y1e
    public final y1e l() {
        jcw jcwVar = ml6.d;
        if (this == jcwVar) {
            yll.n("trying to create includer cycle", null);
            return null;
        }
        y1e y1eVar = this.b;
        if (y1eVar == jcwVar) {
            return this;
        }
        return y1eVar != null ? new jcw(y1eVar.l()) : new jcw(jcwVar);
    }

    @Override // defpackage.y1e
    public final ms5 n(unm unmVar, File file) {
        lp3 lp3Var = (lp3) unmVar.d;
        ecw ecwVar = qr5.a;
        e2 e2Var = ((e2) a(new mr5(), file.getPath(), lp3Var)).c.b;
        y1e y1eVar = this.b;
        return y1eVar != null ? e2Var.f(y1eVar.n(unmVar, file)) : e2Var;
    }

    @Override // defpackage.y1e
    public final ms5 s(unm unmVar, URL url) {
        e2 e2Var = yop.f(url, (lp3) unmVar.d).g().c.b;
        y1e y1eVar = this.b;
        return y1eVar != null ? e2Var.f(y1eVar.s(unmVar, url)) : e2Var;
    }
}
