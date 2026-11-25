package defpackage;

import com.google.android.gms.internal.ads.zzbkm;
import com.google.android.gms.internal.ads.zzbqr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wb50 {
    public final pb50 a;
    public final n950 b;
    public final Object c = new Object();
    public final ArrayList d = new ArrayList();
    public boolean e;

    public wb50(pb50 pb50Var, n950 n950Var) {
        this.a = pb50Var;
        this.b = n950Var;
    }

    public final JSONArray a() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.c) {
            try {
                if (!this.e) {
                    pb50 pb50Var = this.a;
                    if (!pb50Var.b) {
                        ub50 ub50Var = new ub50(this);
                        pb50 pb50Var2 = this.a;
                        pb50Var2.getClass();
                        pb50Var2.e.b.k(new l650(pb50Var2, ub50Var, (byte) 2), pb50Var2.j);
                        return jSONArray;
                    }
                    b(pb50Var.a());
                }
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((vb50) it.next()).a());
                }
                return jSONArray;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(List list) {
        zzbqr zzbqrVar;
        m950 m950VarA;
        m950 m950VarA2;
        zzbqr zzbqrVar2;
        synchronized (this.c) {
            try {
                if (this.e) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzbkm zzbkmVar = (zzbkm) it.next();
                    qa40 qa40Var = xa40.Y8;
                    qb40 qb40Var = qb40.d;
                    String string = (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue() || (m950VarA2 = this.b.a(zzbkmVar.b)) == null || (zzbqrVar2 = m950VarA2.c) == null) ? "" : zzbqrVar2.toString();
                    String str = string;
                    boolean z = ((Boolean) qb40Var.c.a(xa40.Z8)).booleanValue() && (m950VarA = this.b.a(zzbkmVar.b)) != null && m950VarA.d;
                    ArrayList arrayList = this.d;
                    String str2 = zzbkmVar.b;
                    m950 m950VarA3 = this.b.a(str2);
                    String string2 = (m950VarA3 == null || (zzbqrVar = m950VarA3.b) == null) ? "" : zzbqrVar.toString();
                    arrayList.add(new vb50(zzbkmVar.c ? 1 : 0, zzbkmVar.d, str2, str, string2, zzbkmVar.e, z));
                }
                this.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
