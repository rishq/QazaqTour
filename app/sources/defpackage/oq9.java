package defpackage;

import androidx.fragment.app.Fragment;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.record.dialog.EnableNotificationsDialog;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfileActivity;
import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import com.qazaqtour.model.rpc.Error;
import com.qazaqtour.model.rpc.ErrorCollection;
import io.ktor.server.engine.ApplicationEngine;
import io.ktor.server.engine.CommandLineConfig;
import io.ktor.server.engine.EmbeddedServerKt;
import io.ktor.server.engine.EngineConnectorConfig;
import io.ktor.server.netty.EngineMain;
import io.ktor.server.netty.NettyApplicationEngine;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oq9 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oq9(ky9 ky9Var, s39 s39Var) {
        this.b = (byte) 4;
        this.c = ky9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v22 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        String strConcat;
        StringBuilder sb;
        int i;
        ErrorCollection errorCollection;
        byte b = this.b;
        mr9 mr9Var = 0;
        error = null;
        error = null;
        error = null;
        Error error = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ssq ssqVar = (ssq) obj;
                ((voh) obj2).invoke(ssqVar, Float.valueOf(Float.intBitsToFloat((int) (a930.N(ssqVar, false) >> 32))));
                ssqVar.a();
                return Unit.a;
            case 1:
                ssq ssqVar2 = (ssq) obj;
                ((x87) obj2).invoke(ssqVar2, Float.valueOf(Float.intBitsToFloat((int) (a930.N(ssqVar2, false) & 4294967295L))));
                ssqVar2.a();
                return Unit.a;
            case 2:
                xp9 xp9Var = (xp9) obj2;
                long j = ((z1o) obj).a;
                Iterator it = xp9Var.b.h().k.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        t0i t0iVar = (t0i) next;
                        int i2 = t0iVar.o;
                        int i3 = t0iVar.p + i2;
                        int iIntBitsToFloat = (int) Float.intBitsToFloat((int) (j & 4294967295L));
                        if (i2 > iIntBitsToFloat || iIntBitsToFloat > i3) {
                        }
                    } else {
                        next = null;
                    }
                }
                t0i t0iVar2 = (t0i) next;
                if (t0iVar2 != null) {
                    Object obj3 = t0iVar2.l;
                    mr9Var = obj3 instanceof mr9 ? (mr9) obj3 : 0;
                    if (mr9Var != 0) {
                        xp9Var.g = t0iVar2;
                        ((nqw) xp9Var.d).setValue(Integer.valueOf(mr9Var.a));
                    }
                }
                return Unit.a;
            case 3:
                ((ke20) obj2).a.j();
                return Unit.a;
            case 4:
                ky9 ky9Var = (ky9) obj;
                String str = ((ky9) obj2) == ky9Var ? " > " : "   ";
                if (!(ky9Var instanceof g45)) {
                    if (ky9Var instanceof utv) {
                        sb = new StringBuilder("SetComposingTextCommand(text.length=");
                        utv utvVar = (utv) ky9Var;
                        sb.append(utvVar.a.c.length());
                        sb.append(", newCursorPosition=");
                        i = utvVar.b;
                    } else if (ky9Var instanceof ttv) {
                        strConcat = ((ttv) ky9Var).toString();
                    } else if (ky9Var instanceof qv8) {
                        strConcat = ((qv8) ky9Var).toString();
                    } else if (ky9Var instanceof rv8) {
                        strConcat = ((rv8) ky9Var).toString();
                    } else if (ky9Var instanceof duv) {
                        strConcat = ((duv) ky9Var).toString();
                    } else if (ky9Var instanceof g2d) {
                        strConcat = "FinishComposingTextCommand()";
                    } else if (ky9Var instanceof yu8) {
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strA = tos.a.b(ky9Var.getClass()).A();
                        if (strA == null) {
                            strA = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strA);
                    }
                    return str.concat(strConcat);
                }
                sb = new StringBuilder("CommitTextCommand(text.length=");
                g45 g45Var = (g45) ky9Var;
                sb.append(g45Var.a.c.length());
                sb.append(", newCursorPosition=");
                i = g45Var.b;
                strConcat = rr4.p(sb, i, CoreConstants.RIGHT_PARENTHESIS_CHAR);
                return str.concat(strConcat);
            case 5:
                EditProfileActivity editProfileActivity = (EditProfileActivity) obj2;
                c4o c4oVar = (c4o) obj;
                int i4 = EditProfileActivity.q;
                c4oVar.getClass();
                if (editProfileActivity.getSupportFragmentManager().K() == 1) {
                    editProfileActivity.finish();
                } else {
                    q6c.a(c4oVar, editProfileActivity.getOnBackPressedDispatcher());
                }
                return Unit.a;
            case 6:
                zd5 zd5Var = (zd5) obj2;
                xcr xcrVar = (xcr) obj;
                xcrVar.getClass();
                if (xcrVar instanceof wcr) {
                    return new xe5(new xe5(zd5Var, new jz9((byte) 0), null, (byte) 0), new dx9((byte) 3), null, (byte) 1);
                }
                if (xcrVar instanceof vcr) {
                    return ddw.f(new myi(new kz9(((vcr) xcrVar).a)));
                }
                k530.a();
                return null;
            case 7:
                return EmbeddedServerKt.embeddedServer$lambda$3((EngineConnectorConfig[]) obj2, (ApplicationEngine.Configuration) obj);
            case 8:
                dvp dvpVar = (dvp) obj2;
                v7a v7aVar = (v7a) obj;
                v7aVar.getClass();
                v7aVar.q(dvpVar.a, dvpVar.b.toString());
                return Unit.a;
            case 9:
                bih bihVar = (bih) obj;
                bihVar.getClass();
                Set setEntrySet = ((l8a) obj2).a().entrySet();
                ArrayList<Map.Entry> arrayList = new ArrayList();
                for (Object obj4 : setEntrySet) {
                    if (((k8a) ((Map.Entry) obj4).getValue()).b == pkr.PERMANENT) {
                        arrayList.add(obj4);
                    }
                }
                int iA = rjk.a(jz4.q(10, arrayList));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Map.Entry entry : arrayList) {
                    linkedHashMap.put(entry.getKey(), ((k8a) entry.getValue()).a);
                }
                bihVar.U0("io.embrace.session.properties", linkedHashMap);
                return Unit.a;
            case 10:
                EnableNotificationsDialog enableNotificationsDialog = (EnableNotificationsDialog) obj;
                enableNotificationsDialog.getClass();
                enableNotificationsDialog.s = (n7m) obj2;
                return Unit.a;
            case 11:
                return EngineMain.createServer$lambda$0((CommandLineConfig) obj2, (NettyApplicationEngine.Configuration) obj);
            case 12:
                sra sraVar = (sra) obj2;
                Object obj5 = sraVar.b.get(tos.a.b(obj.getClass()));
                rra rraVar = obj5 instanceof rra ? (rra) obj5 : null;
                sraVar.c.get(obj);
                return rraVar != null ? new nnl(obj, rraVar.b.invoke(obj), (Map) rraVar.c.invoke(obj), rraVar.d) : (nnl) sraVar.a.invoke(obj);
            case 13:
                yct yctVar = (yct) obj2;
                Throwable th = (Throwable) obj;
                th.getClass();
                if (th instanceof HttpException) {
                    try {
                        errorCollection = (ErrorCollection) yctVar.d(ErrorCollection.class, new Annotation[0]).Q(((HttpException) th).c.c);
                    } catch (IOException unused) {
                        errorCollection = null;
                    }
                    if (errorCollection != null && errorCollection.getErrors() != null && errorCollection.getErrors().size() != 0) {
                        error = errorCollection.getErrors().get(0);
                    }
                    break;
                }
                if (error == null) {
                    return qgn.p(th);
                }
                String message = error.getMessage();
                message.getClass();
                return qgn.p(new i63(message, th));
            case 14:
                ymb ymbVar = (ymb) obj2;
                p7b p7bVar = (p7b) obj;
                p7bVar.getClass();
                p7bVar.h = Integer.valueOf(ymbVar.a);
                p7bVar.j = Integer.valueOf(ymbVar.b);
                return Unit.a;
            case 15:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                czj czjVar = (czj) ((tmw) obj2).c.d;
                czjVar.b.setValue(czjVar, czj.c[0], zBooleanValue ? "wifi" : "all");
                return Unit.a;
            case 16:
                gjb gjbVar = (gjb) obj2;
                ool oolVar = (ool) obj;
                oolVar.getClass();
                gjbVar.getClass();
                oolVar.i = gjbVar;
                oolVar.f = false;
                oolVar.a(-1);
                Unit unit = Unit.a;
                oolVar.f = true;
                oolVar.g = false;
                oolVar.b = true;
                return Unit.a;
            case 17:
                ddc ddcVar = (ddc) obj;
                ddcVar.getClass();
                ((a6a) obj2).d(new kmb(ddcVar));
                return Unit.a;
            case 18:
                vzf vzfVar = (vzf) obj2;
                bfi bfiVar = (bfi) obj;
                bfiVar.getClass();
                if (bfiVar instanceof afi) {
                    String str2 = ((afi) bfiVar).d;
                    vzfVar.getClass();
                    dl20 dl20Var = vzfVar.c;
                    ozf ozfVar = new ozf(str2);
                    qxa qxaVar = dl20Var.c;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(ozfVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) ozfVar, (Continuation) mr9Var, (byte) 29), 3);
                } else {
                    if (!(bfiVar instanceof zei)) {
                        k530.a();
                        return null;
                    }
                    vzfVar.C6(((zei) bfiVar).d);
                }
                return Unit.a;
            case 19:
                wc5 wc5Var = (wc5) obj;
                wc5Var.getClass();
                ((p9b) obj2).d = wc5Var;
                return Unit.a;
            case 20:
                wc5 wc5Var2 = (wc5) obj2;
                y60 y60VarA = y60.a(y60.e, ((Long) obj).longValue(), 0L, 13);
                uc5 uc5Var = wc5Var2 instanceof uc5 ? (uc5) wc5Var2 : null;
                return Boolean.valueOf(uc5Var != null ? xc5.c(uc5Var).c(y60VarA) : false);
            case 21:
                ((gj9) obj).getClass();
                return new ik((fac) obj2, (byte) 10);
            case 22:
                ((pbc) obj2).c.a(new j220(((h220) obj).a.getLocalId()));
                return Unit.a;
            case 23:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.g(mivVar, ((onx) obj2).getSerializedName());
                return Unit.a;
            case 24:
                sb60 sb60Var = (sb60) obj2;
                fy10 fy10Var = (fy10) obj;
                fy10Var.getClass();
                tb60 tb60Var = (tb60) sb60Var.h;
                Fragment fragment = (Fragment) sb60Var.c;
                boolean zR = ((hm2) sb60Var.g).k.r(fy10Var.getRemoteId());
                long userId = fy10Var.getUserId();
                long localId = fy10Var.getLocalId();
                long remoteId = fy10Var.getRemoteId();
                fragment.getClass();
                l8i viewLifecycleOwner = fragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new fd6(userId, zR, localId, remoteId, tb60Var, fragment, null), 3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                jmc jmcVar = (jmc) obj2;
                i16 i16Var = (i16) obj;
                i16Var.getClass();
                return i16Var instanceof h16 ? new tz00("", Boolean.TRUE, Boolean.FALSE) : new tz00(jmcVar.a.getString(R.string.connect), Boolean.FALSE, Boolean.TRUE);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ov9 ov9Var = (ov9) obj2;
                Map map = (Map) obj;
                map.getClass();
                return coc.getFeed$default((coc) ov9Var.b, ((hm2) ov9Var.d).k.p(), qoc.MY_FEED.getRemoteId(), 0, map, 4, null);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Boolean.valueOf(Intrinsics.f(((yb1) obj).a, ((yb1) obj2).a));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                FirstPartyReviewsFragment firstPartyReviewsFragment = (FirstPartyReviewsFragment) obj2;
                oyr oyrVar = (oyr) obj;
                dgh[] dghVarArr = FirstPartyReviewsFragment.o;
                oyrVar.getClass();
                long j2 = firstPartyReviewsFragment.k;
                l8i viewLifecycleOwner2 = firstPartyReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                return new pyr(j2, viewLifecycleOwner2, oyrVar);
            default:
                cil cilVar = (cil) obj2;
                Object[] objArr = cilVar.b;
                int i5 = cilVar.d;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((nok) objArr[i6]).b();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ oq9(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
