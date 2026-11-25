package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaMetadataRetriever;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import com.qazaqtour.shared.premium.upsell.ui.embedded.k;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sno extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sno(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                return new sno((ipo) obj2, continuation, (byte) 0);
            case 1:
                return new sno((vap) obj2, continuation, (byte) 1);
            case 2:
                return new sno((swp) obj2, continuation, (byte) 2);
            case 3:
                return new sno((dzp) obj2, continuation, (byte) 3);
            case 4:
                return new sno((pfq) obj2, continuation, (byte) 4);
            case 5:
                return new sno((boq) obj2, continuation, (byte) 5);
            case 6:
                return new sno((SharedPreferences.Editor) obj2, continuation, (byte) 6);
            case 7:
                return new sno((q3r) obj2, continuation, (byte) 7);
            case 8:
                return new sno((PrivateContentsInListModalDialog) obj2, continuation, (byte) 8);
            case 9:
                return new sno((f000) obj2, continuation, (byte) 9);
            case 10:
                return new sno((RecordingDetailFragment) obj2, continuation, (byte) 10);
            case 11:
                return new sno((dfs) obj2, continuation, (byte) 11);
            case 12:
                return new sno((RecordingEditFragment) obj2, continuation, (byte) 12);
            case 13:
                return new sno((RecordingSaveFlowFragment) obj2, continuation, HttpConstants.CR);
            case 14:
                return new sno((zxm) obj2, continuation, (byte) 14);
            case 15:
                return new sno((s5t) obj2, continuation, (byte) 15);
            case 16:
                return new sno((myr) obj2, continuation, (byte) 16);
            case 17:
                return new sno((e000) obj2, continuation, (byte) 17);
            case 18:
                return new sno((mnu) obj2, continuation, (byte) 18);
            case 19:
                return new sno((yuu) obj2, continuation, (byte) 19);
            case 20:
                return new sno((ntv) obj2, continuation, (byte) 20);
            case 21:
                return new sno((p1w) obj2, continuation, (byte) 21);
            case 22:
                return new sno((oew) obj2, continuation, (byte) 22);
            case 23:
                return new sno((cmw) obj2, continuation, (byte) 23);
            case 24:
                return new sno((d7x) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new sno((sez) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new sno((fvz) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new sno((jhv) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new sno((ch10) obj2, continuation, (byte) 28);
            default:
                return new sno((Activity) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((sno) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((sno) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((sno) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((sno) create((jyk) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((sno) create((Boolean) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((sno) create((vuz) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((sno) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:123:0x03df  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object next;
        qlo qloVar;
        String str;
        Object value;
        nyr nyrVarB6;
        Integer num;
        byte b = this.h;
        tqz tqzVar = tqz.a;
        byte b2 = 9;
        byte b3 = 1;
        byte b4 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ipo ipoVar = (ipo) obj2;
                Iterator it = ((Iterable) ipoVar.N.b.getValue()).iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                        qlo.Companion.getClass();
                    } else {
                        next = null;
                    }
                    qloVar = (qlo) next;
                    if (qloVar != null) {
                        vi viVar = ipoVar.r;
                        fa00 fa00Var = (fa00) ipoVar.S.b.getValue();
                        MapPageContext mapPageContext = ipoVar.t;
                        viVar.getClass();
                        mapPageContext.getClass();
                        viVar.a.b(new m6k(dz0.b(mapPageContext), dz0.c(qloVar), fa00Var != null ? String.valueOf(fa00Var.a) : null));
                    }
                    return Unit.a;
                } while (!qlo.e.contains((qlo) next));
                qloVar = (qlo) next;
                if (qloVar != null) {
                    vi viVar2 = ipoVar.r;
                    fa00 fa00Var2 = (fa00) ipoVar.S.b.getValue();
                    MapPageContext mapPageContext2 = ipoVar.t;
                    viVar2.getClass();
                    mapPageContext2.getClass();
                    viVar2.a.b(new m6k(dz0.b(mapPageContext2), dz0.c(qloVar), fa00Var2 != null ? String.valueOf(fa00Var2.a) : null));
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vap vapVar = (vap) obj2;
                y1x y1xVar = vapVar.q;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                vapVar.q = uq50.O(new ced(j740.v(((zif) vapVar.f).a(ffe.b)), new tap(vapVar, objArr == true ? 1 : 0, b4), b4), a930.G(vapVar));
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(((swp) obj2).b.a());
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dzp dzpVar = (dzp) obj2;
                dzpVar.m.l(null);
                ln1.f0(a930.G(dzpVar), dzpVar.g, null, new bio((Object) dzpVar, (Continuation) (objArr2 == true ? 1 : 0), (byte) 6), 2);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pfq pfqVar = (pfq) obj2;
                Context context = pfqVar.b;
                jfv jfvVar = pfqVar.c;
                TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
                int i = jiy.a[jfvVar.ordinal()];
                if (i == 1) {
                    str = "edittext";
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    str = "textview";
                }
                TextClassifier textClassifierCreateTextClassificationSession = textClassificationManager.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str).build());
                pfqVar.f = textClassifierCreateTextClassificationSession;
                return textClassifierCreateTextClassificationSession;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((boq) obj2).n.m(null, doq.a);
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(((SharedPreferences.Editor) obj2).commit());
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((q3r) obj2).getClass();
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) obj2;
                xcj xcjVar = privateContentsInListModalDialog.t;
                if (xcjVar == null) {
                    Intrinsics.l("logCollabListModalAnalytics");
                    throw null;
                }
                long j = ((t9r) privateContentsInListModalDialog.v.getValue()).a;
                f6l f6lVar = f6l.PrivateContentsInListModal;
                r9r r9rVar = new r9r(privateContentsInListModalDialog, b3);
                f6lVar.getClass();
                xcjVar.a.b((sy0) r9rVar.invoke(new su4((String) null, String.valueOf(j), f6lVar.getModalType(), (Boolean) null, 25)));
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                f000 f000Var = (f000) obj2;
                ((uhl) f000Var.c).setValue(Boolean.FALSE);
                ((Function1) f000Var.d).invoke(tqzVar);
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj2;
                wvh wvhVar = recordingDetailFragment.v;
                if (wvhVar != null) {
                    ((fhf) wvhVar.get()).a(new bbs(recordingDetailFragment, (byte) 14));
                    return Unit.a;
                }
                Intrinsics.l("handleAccessMediaLocationPermissionsUseCase");
                throw null;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((dfs) obj2).J6(jyk.PushNotification);
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                RecordingEditFragment recordingEditFragment = (RecordingEditFragment) obj2;
                wvh wvhVar2 = recordingEditFragment.l;
                if (wvhVar2 != null) {
                    ((fhf) wvhVar2.get()).a(new rfs(recordingEditFragment, b3));
                    return Unit.a;
                }
                Intrinsics.l("handleAccessMediaLocationPermissionsUseCase");
                throw null;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                RecordingSaveFlowFragment recordingSaveFlowFragment = (RecordingSaveFlowFragment) obj2;
                wvh wvhVar3 = recordingSaveFlowFragment.E;
                if (wvhVar3 != null) {
                    ((fhf) wvhVar3.get()).a(new khs(recordingSaveFlowFragment, (byte) 4));
                    return Unit.a;
                }
                Intrinsics.l("handleAccessMediaLocationPermissionsUseCase");
                throw null;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((LinkedHashMap) ((zxm) obj2).d).clear();
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((s5t) obj2).B6();
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                myr myrVar = (myr) obj2;
                b6x b6xVar = myrVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((nyr) b6xVar.U4()).getClass();
                    ir5 ir5Var = myrVar.e;
                    nyrVarB6 = myrVar.U4();
                    ir5Var.getClass();
                    nyrVarB6.getClass();
                } while (!e6xVar.k(value, nyr.c(nyrVarB6, null, null, null, null, 0, 0L, 191)));
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((e000) obj2).a.invoke(tqzVar);
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mnu mnuVar = (mnu) obj2;
                y1x y1xVar2 = mnuVar.p;
                if (y1xVar2 != null) {
                    y1xVar2.a(null);
                }
                mnuVar.p = uq50.O(new ced(j740.v(((zif) mnuVar.h).a(ffe.b)), new egt(mnuVar, objArr3 == true ? 1 : 0, b2), b4), a930.G(mnuVar));
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = ((yuu) obj2).h;
                Boolean bool = Boolean.FALSE;
                e6xVar2.getClass();
                e6xVar2.m(null, bool);
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ntv) obj2).b.getClass();
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((p1w) obj2).J6(new vxk(null));
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((oew) obj2).B6();
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List<hc8> list = (List) khg.x0(((cmw) obj2).a.a, true, true, new xb8((byte) 7));
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (hc8 hc8Var : list) {
                    arrayList.add(new ykw(hc8Var.a, hc8Var.b));
                }
                return arrayList;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d7x d7xVar = (d7x) obj2;
                d7xVar.f.b(new kro(null, null, null, null, null, null, null, null, null, null, null, null, kp0.TrailCardRouteCard, null, op0.TrailPage, null, null, String.valueOf(d7xVar.g), 16121855));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                sez sezVar = (sez) obj2;
                sezVar.d().B6(new szl(sezVar.H));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((fvz) obj2).C6();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jhv jhvVar = (jhv) obj2;
                ln1.f0(a930.G(jhvVar), null, null, new k(jhvVar, rvz.a, null), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        MediaMetadataRetriever mediaMetadataRetriever2 = mediaMetadataRetriever;
                        mediaMetadataRetriever2.setDataSource(((ch10) obj2).c.getAbsolutePath());
                        String strExtractMetadata = mediaMetadataRetriever2.extractMetadata(9);
                        if (strExtractMetadata != null) {
                            num = new Integer(Integer.parseInt(strExtractMetadata));
                            break;
                        } else {
                            num = null;
                        }
                        sm30.p(mediaMetadataRetriever, null);
                        return num;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            sm30.p(mediaMetadataRetriever, th);
                            throw th2;
                        }
                    }
                } catch (Exception unused) {
                    us5 us5Var = vil.a;
                    vil.a.getClass();
                    return null;
                }
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
        }
    }
}
