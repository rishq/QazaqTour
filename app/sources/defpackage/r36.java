package defpackage;

import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;
import io.ktor.http.CookieKt;
import io.ktor.http.CookieUtilsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r36 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ r36(byte b) {
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        n56 n56Var;
        List list;
        n56 n56Var2;
        List list2;
        n56 n56Var3;
        List list3;
        n56 n56Var4;
        List list4;
        byte b = 15;
        boolean z = true;
        byte b2 = 0;
        kyi kyiVar = 0;
        switch (this.b) {
            case 0:
                b66 b66Var = (b66) obj;
                vs5 vs5Var = ConnectionsFragment.r;
                b66Var.getClass();
                return b66Var.e;
            case 1:
                b66 b66Var2 = (b66) obj;
                vs5 vs5Var2 = ConnectionsFragment.r;
                b66Var2.getClass();
                return b66Var2.b;
            case 2:
                b66 b66Var3 = (b66) obj;
                vs5 vs5Var3 = ConnectionsFragment.r;
                b66Var3.getClass();
                return Boolean.valueOf(b66Var3.f);
            case 3:
                long jLongValue = ((Long) obj).longValue();
                fv5 fv5Var = ConnectionsListFragment.o;
                return new b36(jLongValue, b2);
            case 4:
                Pair pair = (Pair) obj;
                pair.getClass();
                return bti.b0((p0p) pair.b, new qx5(pair.c, (Continuation) kyiVar, (byte) 6));
            case 5:
                b66 b66Var4 = (b66) obj;
                b66Var4.getClass();
                return Boolean.valueOf((b66Var4.e instanceof kyi) && (b66Var4.c instanceof kyi) && (b66Var4.b instanceof kyi) && (b66Var4.d instanceof kyi));
            case 6:
                z36 z36Var = (z36) obj;
                z36Var.getClass();
                return w52.v(new i16[]{z36Var.b, z36Var.a});
            case 7:
                List list5 = (List) obj;
                list5.getClass();
                a16 a16Var = a16.REFERRAL_BANNER;
                a16Var.getClass();
                return CollectionsKt.t0(list5, new e16(a16Var));
            case 8:
                y.a("integrationDebug", "integrations: " + ((List) obj));
                return Unit.a;
            case 9:
                b66 b66Var5 = (b66) obj;
                b66Var5.getClass();
                qyi qyiVar = b66Var5.c;
                kyi kyiVar2 = qyiVar instanceof kyi ? (kyi) qyiVar : null;
                long size = 0;
                long size2 = (kyiVar2 == null || (n56Var4 = (n56) kyiVar2.a) == null || (list4 = n56Var4.b) == null) ? 0L : list4.size();
                qyi qyiVar2 = b66Var5.e;
                kyi kyiVar3 = qyiVar2 instanceof kyi ? (kyi) qyiVar2 : null;
                long size3 = (kyiVar3 == null || (n56Var3 = (n56) kyiVar3.a) == null || (list3 = n56Var3.b) == null) ? 0L : list3.size();
                qyi qyiVar3 = b66Var5.d;
                kyi kyiVar4 = qyiVar3 instanceof kyi ? (kyi) qyiVar3 : null;
                long size4 = (kyiVar4 == null || (n56Var2 = (n56) kyiVar4.a) == null || (list2 = n56Var2.b) == null) ? 0L : list2.size();
                qyi qyiVar4 = b66Var5.b;
                kyiVar = qyiVar4 instanceof kyi ? (kyi) qyiVar4 : 0;
                if (kyiVar != 0 && (n56Var = (n56) kyiVar.a) != null && (list = n56Var.b) != null) {
                    size = list.size();
                }
                return new k36(size2, size3, size4, size);
            case 10:
                lg6 lg6Var = (lg6) obj;
                lg6Var.getClass();
                return Boolean.valueOf(lg6Var.d);
            case 11:
                lg6 lg6Var2 = (lg6) obj;
                lg6Var2.getClass();
                return Boolean.valueOf(!lg6Var2.e && lg6Var2.i.c());
            case 12:
                lg6 lg6Var3 = (lg6) obj;
                lg6Var3.getClass();
                return Boolean.valueOf(lg6Var3.h instanceof nzi);
            case 13:
                h220 h220Var = (h220) obj;
                h220Var.getClass();
                return ug6.a(h220Var);
            case 14:
                return new kg(((Long) obj).longValue());
            case 15:
                ak6 ak6Var = (ak6) obj;
                ak6Var.getClass();
                if (ak6Var instanceof bk6) {
                    return new v52(ak6Var, (byte) 2);
                }
                if (ak6Var instanceof ck6) {
                    nk6 nk6Var = nk6.a;
                    return new rz4(isg.c0(zlv.r(zlv.k(zlv.k(new p1d(CollectionsKt.J(((ck6) ak6Var).a), true, f6.u), new r36((byte) 16)), new r36(b)))), (byte) 0);
                }
                k530.a();
                return null;
            case 16:
                dk6 dk6Var = (dk6) obj;
                dk6Var.getClass();
                return CollectionsKt.J(dk6Var.a);
            case 17:
                xr xrVar = (xr) obj;
                xrVar.getClass();
                xr.a(xrVar, z0v.a, 63);
                xr.c(xrVar, null, z0v.b, 15);
                xr.b(xrVar, null, z0v.c, 3);
                return Unit.a;
            case 18:
                xr xrVar2 = (xr) obj;
                xrVar2.getClass();
                xr.c(xrVar2, null, z0v.e, 15);
                return Unit.a;
            case 19:
                return Boolean.valueOf(CookieUtilsKt.isDelimiter(((Character) obj).charValue()));
            case 20:
                return Boolean.valueOf(CookieUtilsKt.isNonDelimiter(((Character) obj).charValue()));
            case 21:
                return Boolean.valueOf(CookieUtilsKt.isNonDelimiter(((Character) obj).charValue()));
            case 22:
                return Boolean.valueOf(CookieUtilsKt.isDelimiter(((Character) obj).charValue()));
            case 23:
                return CookieKt.parseClientCookiesHeader$lambda$4((MatchResult) obj);
            case 24:
                return CookieKt.parseClientCookiesHeader$lambda$6((Pair) obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                gu6 gu6Var = (gu6) obj;
                gu6Var.getClass();
                ListId listId = gu6Var.d;
                if ((x2j.l0(listId.c) != null ? listId : null) == null && x2j.l0(listId.b) == null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                gu6 gu6Var2 = (gu6) obj;
                gu6Var2.getClass();
                tt6 tt6Var = gu6Var2.c;
                if (tt6Var != null) {
                    if (tt6Var instanceof rt6) {
                        return gu6Var2.b;
                    }
                    if (tt6Var instanceof st6) {
                        return "";
                    }
                }
                k530.a();
                return null;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                gu6 gu6Var3 = (gu6) obj;
                gu6Var3.getClass();
                return Boolean.valueOf(gu6Var3.c instanceof rt6);
            default:
                gu6 gu6Var4 = (gu6) obj;
                fv5 fv5Var2 = CreateListFragment.k;
                gu6Var4.getClass();
                return new Pair(gu6Var4.a, Integer.valueOf(gu6Var4.e));
        }
    }
}
