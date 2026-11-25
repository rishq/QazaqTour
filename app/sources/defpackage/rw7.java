package defpackage;

import android.database.Cursor;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rw7 implements wb {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rw7(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.wb
    public final void run() throws q2 {
        Object fctVar;
        byte b = this.b;
        String str = "";
        byte b2 = 2;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                q0e q0eVar = (q0e) obj2;
                String str2 = (String) obj;
                new s5d((byte) 2);
                gvp gvpVar = new gvp("DBUtil", "dumpTablesAndCounts");
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                Cursor cursorR = q0eVar.r("SELECT name FROM sqlite_master WHERE type='table'", new Object[0]);
                ((ykg) lgjVar.o()).g(gvpVar, new ruw("Retrieved tables", gvpVar.asSpanRoot()), hvw.a("Retrieved tables"));
                try {
                    try {
                        if (cursorR.moveToFirst()) {
                            do {
                                String string = cursorR.getString(0);
                                try {
                                    Cursor cursorR2 = q0eVar.r("SELECT COUNT(*) FROM " + string, new Object[0]);
                                    if (cursorR2.getCount() == 1) {
                                        cursorR2.moveToFirst();
                                        y.e(str2, "Table: " + string + " = " + cursorR2.getLong(0));
                                    }
                                    cursorR2.close();
                                } catch (Exception e) {
                                    y.b(str2, "Error retrieving count for " + string, e);
                                }
                            } while (cursorR.moveToNext());
                        }
                    } catch (Exception e2) {
                        y.b(str2, "Error retrieving retrieving tables and counts for database", e2);
                        break;
                    }
                    cursorR.close();
                    str = StringsKt.T("") ? null : "";
                    if (str != null) {
                        ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                    }
                    lgjVar.c(gvpVar);
                    return;
                } catch (Throwable th) {
                    cursorR.close();
                    throw th;
                }
            case 1:
                rgk rgkVar = (rgk) obj2;
                ln1.f0(rgkVar.c, null, null, new pgk(rgkVar, (List) obj, (Continuation) null), 3);
                return;
            case 2:
                ((qdf) ((q6s) obj2).c).a((s0k) obj, Boolean.TRUE);
                return;
            default:
                qty qtyVar = (qty) obj2;
                List<s0k> list = (List) obj;
                v93 v93Var = qtyVar.e;
                String str3 = qtyVar.d;
                byte b3 = 10;
                if (!uq50.p(v93Var)) {
                    throw new q2((byte) 10);
                }
                for (s0k s0kVar : list) {
                    y.a(str3, "deleting map layer download " + s0kVar);
                    khg.x0(qtyVar.d().A().a, false, true, new n9(s0kVar.h(), b3));
                    khg.x0(qtyVar.d().C().a, false, true, new n9(s0kVar.h(), (byte) 12));
                    s58 s58VarZ = qtyVar.d().z();
                    ((Number) khg.x0(s58VarZ.a, false, true, new q58(s58VarZ, s0kVar, b2))).intValue();
                }
                try {
                    ect ectVar = gct.c;
                    str3.getClass();
                    new s5d((byte) 2);
                    gvp gvpVar2 = new gvp(str3, "purgeOrphanedStoreTiles");
                    aaa aaaVar2 = aaa.b;
                    aaaVar2.getClass();
                    lgj lgjVar2 = new lgj(new anc(new z(aaaVar2), qfj.INFO), (byte) 0);
                    lgjVar2.f(gvpVar2);
                    int iIntValue = ((Number) khg.x0(qtyVar.d().D().a, false, true, new ij((byte) 22))).intValue();
                    y.a(str3, ((Number) khg.x0(qtyVar.d().D().a, true, false, new ij((byte) 21))).longValue() + " store tiles remaining after " + iIntValue + " purging orphans");
                    if (StringsKt.T("")) {
                        str = null;
                    }
                    if (str != null) {
                        ((ykg) lgjVar2.o()).g(gvpVar2, new ruw(str, gvpVar2.asSpanRoot()), hvw.a(str));
                    }
                    lgjVar2.c(gvpVar2);
                    fctVar = Unit.a;
                    break;
                } catch (Throwable th2) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th2);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    y.b(str3, "Failed to purge orphaned tiles", thB);
                    return;
                }
                return;
        }
    }
}
