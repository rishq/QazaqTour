package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.model.rpc.request.EmailValidationRequest;
import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import com.qazaqtour.model.rpc.response.UserListCollectionResponse;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z5e implements uw3, uin, ifw, rfu, pe5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ z5e(long j, jpi jpiVar, IQazaqTourService.IdArrayRequest idArrayRequest) {
        this.b = (byte) 3;
        this.c = j;
        this.d = jpiVar;
        this.e = idArrayRequest;
    }

    @Override // defpackage.rfu
    public Object apply(Object obj) {
        String str = (String) this.d;
        fdj fdjVar = (fdj) this.e;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(fdjVar.getNumber())});
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.c;
            if (z) {
                sQLiteDatabase.execSQL(d6e.j(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(fdjVar.getNumber())});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(fdjVar.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 2:
                y60 y60Var = (y60) obj;
                u020 u020VarU = ((jpi) obj2).s.d.U();
                r020.b bVar = r020.b.Trail;
                Long lValueOf = Long.valueOf(y60Var.b);
                Long lValueOf2 = Long.valueOf(y60Var.a);
                a120 a120Var = (a120) u020VarU;
                a120Var.getClass();
                bVar.getClass();
                qewVar.b(yg8.t((r020) khg.x0(a120Var.a, true, false, new rg3(this.c, (Serializable) bVar, (Serializable) lValueOf, (Serializable) lValueOf2, (byte) 8))));
                break;
            default:
                Class<vew> cls = vew.class;
                cn1.k0(((z420) obj2).w.validateEmail(this.c, new EmailValidationRequest((String) obj)).E(tvu.b).w(tvu.c), new nu00(1, qewVar, cls, "onError", "onError(Ljava/lang/Throwable;)V", 0, (byte) 23), null, new nu00(1, qewVar, cls, "onSuccess", "onSuccess(Ljava/lang/Object;)V", 0, (byte) 24), 2);
                break;
        }
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        qty qtyVar = (qty) this.d;
        String str = (String) this.e;
        String str2 = qtyVar.d;
        long j = this.c;
        String strI = cy3.i(j, "removeLegacyLayers - ", " - ", str);
        str2.getClass();
        byte b = 2;
        new s5d((byte) 2);
        gvp gvpVar = new gvp(str2, strI);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
        lgjVar.f(gvpVar);
        s58 s58VarZ = qtyVar.d().z();
        s58VarZ.getClass();
        bvt bvtVar = s58VarZ.a;
        List<s0k> list = (List) oo3.S(bvtVar.m().minusKey(hct.j), new ww7(bvtVar, new n58(j, str, (byte) 1), (Continuation) null)).d();
        String strH = rr4.h(list.size(), " downloads found");
        ((ykg) lgjVar.o()).g(gvpVar, new ruw(strH, gvpVar.asSpanRoot()), hvw.a(strH));
        for (s0k s0kVar : list) {
            khg.x0(qtyVar.d().C().a, false, true, new n9(s0kVar.a, (byte) 12));
            s58 s58VarZ2 = qtyVar.d().z();
            ((Number) khg.x0(s58VarZ2.a, false, true, new q58(s58VarZ2, s0kVar, b))).intValue();
        }
        String str3 = StringsKt.T("") ? null : "";
        if (str3 != null) {
            ((ykg) lgjVar.o()).g(gvpVar, new ruw(str3, gvpVar.asSpanRoot()), hvw.a(str3));
        }
        lgjVar.c(gvpVar);
        ee5Var.a();
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        byte b = this.b;
        long j = this.c;
        byte b2 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 1:
                lvw lvwVar = (lvw) obj;
                x32 x32Var = new x32(obj2, (Object) ihnVar, this.c, (byte) 10);
                dqi dqiVar = eqi.c;
                ofy ofyVar = lvwVar.a;
                eaz eazVar = lvwVar.b;
                ruw ruwVar = new ruw("syncListOrderDeviceToServer", lvwVar.c);
                lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
                phd.r("syncListOrderDeviceToServer", ofyVar.o(), eazVar, ruwVar);
                try {
                    x32Var.invoke(lvwVar2);
                    phd.k("syncListOrderDeviceToServer", ofyVar.o(), eazVar, ruwVar);
                    return;
                } catch (Throwable th) {
                    phd.k("syncListOrderDeviceToServer", ofyVar.o(), eazVar, lvwVar2.c);
                    throw th;
                }
            case 2:
            default:
                lvw lvwVar3 = (lvw) obj;
                x32 x32Var2 = new x32(obj2, (Object) ihnVar, this.c, (byte) 17);
                ofy ofyVar2 = lvwVar3.a;
                eaz eazVar2 = lvwVar3.b;
                ruw ruwVar2 = new ruw("syncDeviceToServer", lvwVar3.c);
                lvw lvwVar4 = new lvw(ofyVar2, eazVar2, ruwVar2);
                phd.r("syncDeviceToServer", ofyVar2.o(), eazVar2, ruwVar2);
                try {
                    x32Var2.invoke(lvwVar4);
                    phd.k("syncDeviceToServer", ofyVar2.o(), eazVar2, ruwVar2);
                    return;
                } catch (Throwable th2) {
                    phd.k("syncDeviceToServer", ofyVar2.o(), eazVar2, lvwVar4.c);
                    throw th2;
                }
            case 3:
                jpi jpiVar = (jpi) obj2;
                Locale locale = Locale.getDefault();
                long j2 = this.c;
                hvp hvpVar = new hvp("ListWorker", String.format(locale, "retrieveListByRemoteId - %d", Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1)));
                qin qinVar = new qin(jpiVar.t.getLists((IQazaqTourService.IdArrayRequest) obj).E(jpiVar.x).w(jpiVar.y), new api(new bz0(j2, (Object) hvpVar, (byte) 11), (byte) 6), (byte) 2);
                UserListCollectionResponse userListCollectionResponse = UserListCollectionResponse.NONE;
                cn1.d0(userListCollectionResponse, "defaultItem is null");
                cn1.k0(new shn(qinVar, qgn.u(userListCollectionResponse), b2), new pni(ihnVar, (byte) 8), null, new soi(hvpVar, jpiVar, ihnVar, j2), 2);
                return;
            case 4:
                qgn.t((List) obj2).s(new qni(new bz0(j, obj, (byte) 10), (byte) 18), Integer.MAX_VALUE).b(new yuf(ihnVar, (byte) 22));
                ihnVar.a();
                return;
            case 5:
                laz lazVar = (laz) obj;
                hck hckVar = new hck((ock) obj2, this.c, ihnVar, (byte) 0);
                ofy ofyVar3 = lazVar.a;
                eaz eazVar3 = lazVar.b;
                ruw ruwVar3 = new ruw("MapSync", lazVar.c);
                lvw lvwVar5 = new lvw(ofyVar3, eazVar3, ruwVar3);
                phd.r("MapSync", ofyVar3.o(), eazVar3, ruwVar3);
                try {
                    hckVar.invoke(lvwVar5);
                    phd.k("MapSync", ofyVar3.o(), eazVar3, ruwVar3);
                    return;
                } catch (Throwable th3) {
                    phd.k("MapSync", ofyVar3.o(), eazVar3, lvwVar5.c);
                    throw th3;
                }
            case 6:
                String str = (String) obj2;
                sfk sfkVar = (sfk) obj;
                try {
                    new s5d((byte) 2);
                    gvp gvpVar = new gvp("MapWorker", "getMapsForUserLocalId - " + str);
                    aaa aaaVar = aaa.b;
                    aaaVar.getClass();
                    lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                    lgjVar.f(gvpVar);
                    ArrayList arrayListO = ((v78) sfkVar.s).o(j, str, true);
                    String str2 = "Fetched " + arrayListO.size() + " maps";
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str2, gvpVar.asSpanRoot()), hvw.a(str2));
                    ihnVar.c(new MapCollectionResponse(null, arrayListO, null));
                    String str3 = StringsKt.T("") ? null : "";
                    if (str3 != null) {
                        ((ykg) lgjVar.o()).g(gvpVar, new ruw(str3, gvpVar.asSpanRoot()), hvw.a(str3));
                    }
                    lgjVar.c(gvpVar);
                    ihnVar.a();
                    return;
                } catch (Exception e) {
                    tfj.k(sfkVar.F, "MapWorker", rr4.l("Error retrieving maps of type ", str), e, null, null, 24);
                    ihnVar.b(e);
                    return;
                }
        }
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        ww3 ww3Var = (ww3) this.d;
        dif difVar = (dif) this.e;
        k4q.V(ww3Var, tw3Var);
        vw3 vw3Var = ww3Var.c;
        if (!vw3Var.isDone()) {
            vw3Var.k(new y5e(difVar.schedule(new om8(tw3Var, ww3Var, (byte) 21), this.c, TimeUnit.MILLISECONDS), (byte) 1), pg9.b());
        }
        return "TimeoutFuture[" + ww3Var + "]";
    }

    public /* synthetic */ z5e(Object obj, long j, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
        this.e = obj2;
    }

    public /* synthetic */ z5e(Object obj, Object obj2, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = j;
    }
}
