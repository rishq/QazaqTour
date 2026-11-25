package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t71 implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t71(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                u71 u71Var = (u71) obj5;
                m510 m510VarB = ((hqd) u71Var.f).b((gqd) obj, (grd) obj2, ((crd) obj3).a, ((drd) obj4).a);
                if (m510VarB instanceof l510) {
                    Object obj6 = ((l510) m510VarB).b;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                hys hysVar = new hys(m510VarB, u71Var.k);
                u71Var.k = hysVar;
                return hysVar.l();
            case 1:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                ((nsx) obj5).q(new x0e(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
            default:
                y3e y3eVar = (y3e) obj5;
                exh exhVar = (exh) obj;
                ((Integer) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(exhVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 131) != 130)) {
                    y3eVar.invoke(exhVar, wceVar, Integer.valueOf(iIntValue & 14));
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }
}
