package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n63 implements uin, rfu {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n63(long j, Object obj, byte b) {
        this.b = b;
        this.c = j;
        this.d = obj;
    }

    @Override // defpackage.rfu
    public Object apply(Object obj) {
        qv2 qv2Var = (qv2) this.d;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.c));
        String str = qv2Var.a;
        n5r n5rVar = qv2Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(q5r.a(n5rVar))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(q5r.a(n5rVar)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        byte b = this.b;
        long j = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                xh xhVar = (xh) obj;
                tnv.e((lvw) xhVar.e, new x32((Object) xhVar, this.c, (Object) ihnVar, (byte) 1));
                break;
            case 1:
                ihnVar.c(((a120) ((jpi) obj).s.d.U()).c(j));
                ihnVar.a();
                break;
            case 2:
                String strI = d6e.i(j, "getMapByLocalId : ");
                new s5d((byte) 2);
                gvp gvpVar = new gvp("MapWorker", strI);
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                Object objS = ((v78) ((sfk) obj).s).s(j, true);
                if (objS != null) {
                    ihnVar.c(objS);
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw("Data emitted", gvpVar.asSpanRoot()), hvw.a("Data emitted"));
                }
                ihnVar.a();
                String str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                }
                lgjVar.c(gvpVar);
                break;
            case 3:
            default:
                ba20 ba20Var = (ba20) obj;
                v78 v78Var = ba20Var.s;
                g0r g0rVar = ba20Var.v;
                ca20 ca20VarV = v78Var.x.v(j);
                if (ca20VarV != null) {
                    vlf vlfVar = ba20Var.z;
                    Gson gson = ba20Var.w;
                    vlfVar.getClass();
                    wq10 wq10VarS = vlf.S(ca20VarV, gson);
                    if (wq10VarS != null) {
                        ubj ubjVarO = v78Var.k.o(ca20VarV.x);
                        if (ubjVarO != null) {
                            wq10VarS.setLocation(c88.d(ubjVarO));
                        }
                        List list = (List) khg.x0(v78Var.d.S().a, true, false, new ul3(wq10VarS.getLocalId(), (byte) 3));
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ggz ggzVarQ = c88.q(v78Var.g.c(((tx10) it.next()).getTrailAttributeId()));
                            if (ggzVarQ != null) {
                                arrayList.add(ggzVarQ);
                            }
                        }
                        wq10VarS.setFavoriteActivities(arrayList);
                        if (ba20Var.u.k.r(j)) {
                            wq10VarS.setDisplaySpeed(g0rVar.a());
                            wq10VarS.setMarketingLanguagePreference(g0rVar.c());
                            wq10VarS.setUserPrivacyPolicy(ba20Var.e0());
                        }
                        y.a("UserWorker", "user fetched: " + wq10VarS);
                        ihnVar.c(wq10VarS);
                    }
                }
                ihnVar.a();
                break;
            case 4:
                x0y x0yVarW = ((nyx) obj).n.n.w(j, "user_photos");
                long j2 = x0yVarW != null ? x0yVarW.b : -1L;
                if (j2 > 0) {
                    ihnVar.c(Long.valueOf(j2));
                }
                ihnVar.a();
                break;
        }
    }

    public /* synthetic */ n63(Object obj, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
    }
}
