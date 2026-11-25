package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.location.Geocoder;
import android.net.Uri;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.foryou.ForYouActivity;
import com.alltrails.alltrails.ui.gdpremailsignup.GdprEmailSignupFragment;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.guides.GuidesLandingPageActivity;
import com.alltrails.alltrails.ui.trail.flyovers.ui.b;
import com.alltrails.alltrails.ui.user.profile.photo.FullProfilePhotoFragment;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hkd extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hkd(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                hkd hkdVar = new hkd(obj2, continuation, (byte) 0);
                hkdVar.i = obj;
                return hkdVar;
            case 1:
                hkd hkdVar2 = new hkd(continuation, obj2, (byte) 1);
                hkdVar2.i = obj;
                return hkdVar2;
            case 2:
                return new hkd((wtd) this.i, (pur) obj2, continuation, (byte) 2);
            case 3:
                hkd hkdVar3 = new hkd(obj2, continuation, (byte) 3);
                hkdVar3.i = obj;
                return hkdVar3;
            case 4:
                hkd hkdVar4 = new hkd(obj2, continuation, (byte) 4);
                hkdVar4.i = obj;
                return hkdVar4;
            case 5:
                return new hkd((Function0) this.i, (Function1) obj2, continuation, (byte) 5);
            case 6:
                hkd hkdVar5 = new hkd(continuation, obj2, (byte) 6);
                hkdVar5.i = obj;
                return hkdVar5;
            case 7:
                return new hkd((r2e) this.i, (ir5) obj2, continuation, (byte) 7);
            case 8:
                return new hkd((pce) this.i, (Function1) obj2, continuation, (byte) 8);
            case 9:
                return new hkd((String) this.i, (Function1) obj2, continuation, (byte) 9);
            case 10:
                hkd hkdVar6 = new hkd(obj2, continuation, (byte) 10);
                hkdVar6.i = obj;
                return hkdVar6;
            case 11:
                return new hkd((u7e) this.i, (pce) obj2, continuation, (byte) 11);
            case 12:
                return new hkd((ywh) this.i, (uhl) obj2, continuation, (byte) 12);
            case 13:
                hkd hkdVar7 = new hkd(continuation, (GdprEmailSignupFragment) obj2, HttpConstants.CR);
                hkdVar7.i = obj;
                return hkdVar7;
            case 14:
                return new hkd((gke) this.i, (Context) obj2, continuation, (byte) 14);
            case 15:
                hkd hkdVar8 = new hkd(obj2, continuation, (byte) 15);
                hkdVar8.i = obj;
                return hkdVar8;
            case 16:
                return new hkd((File) this.i, (bpe) obj2, continuation, (byte) 16);
            case 17:
                return new hkd((skd) this.i, (z67) obj2, continuation, (byte) 17);
            case 18:
                return new hkd((anc) this.i, (vie) obj2, continuation, (byte) 18);
            case 19:
                return new hkd((ArrayList) this.i, (hqe) obj2, continuation, (byte) 19);
            case 20:
                hkd hkdVar9 = new hkd(obj2, continuation, (byte) 20);
                hkdVar9.i = obj;
                return hkdVar9;
            case 21:
                return new hkd((skd) this.i, (t60) obj2, continuation, (byte) 21);
            case 22:
                return new hkd((hze) this.i, (Uri) obj2, continuation, (byte) 22);
            case 23:
                return new hkd((hze) this.i, (File) obj2, continuation, (byte) 23);
            case 24:
                hkd hkdVar10 = new hkd(obj2, continuation, (byte) 24);
                hkdVar10.i = obj;
                return hkdVar10;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new hkd((xje) this.i, (v6f) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new hkd((skd) this.i, (hyo) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                hkd hkdVar11 = new hkd(continuation, obj2, (byte) 27);
                hkdVar11.i = obj;
                return hkdVar11;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                hkd hkdVar12 = new hkd(obj2, continuation, (byte) 28);
                hkdVar12.i = obj;
                return hkdVar12;
            default:
                return new hkd((xme) this.i, (sy0) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((hkd) create((u1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((hkd) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((hkd) create((wtd) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((hkd) create((ncr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((hkd) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((hkd) create((k1p) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((hkd) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((hkd) create((Locale) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((hkd) create((lxm) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((hkd) create((ujx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((hkd) create((l2f) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((hkd) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((hkd) create((cof) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((hkd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0562  */
    /* JADX WARN: Code duplicated, block: B:170:0x0614  */
    /* JADX WARN: Code duplicated, block: B:175:0x0644 A[LOOP:5: B:163:0x0590->B:175:0x0644, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:245:0x05c9 A[SYNTHETIC] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        shl shlVarC;
        Object value;
        b6j b6jVar;
        b6j a6jVar;
        e6x e6xVar;
        Object value2;
        s2e s2eVarB6;
        q2e q2eVar;
        r2e r2eVar;
        e6x e6xVar2;
        Object value3;
        s2e s2eVarB7;
        q2e q2eVar2;
        Boolean bool;
        boolean zBooleanValue;
        e6x e6xVar3;
        Object value4;
        s2e s2eVarB8;
        e6x e6xVar4;
        Object value5;
        s2e s2eVarB9;
        Long lValueOf;
        long j;
        byte b = this.h;
        byte b2 = 12;
        byte b3 = 3;
        byte b4 = 4;
        byte b5 = 0;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                u1r u1rVar = (u1r) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b bVar = (b) obj2;
                y1x y1xVar = bVar.w;
                Continuation continuation = null;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                bVar.w = null;
                bVar.w = ln1.f0(a930.G(bVar), null, null, new ia(u1rVar, bVar, continuation, (byte) 25), 3);
                return Unit.a;
            case 1:
                Object obj3 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                kol kolVar = (kol) obj3;
                uwl uwlVarW = ((ForYouActivity) obj2).W();
                kolVar.getClass();
                SnapshotStateList snapshotStateList = uwlVarW.a;
                if (!Intrinsics.f((kol) CollectionsKt.U(snapshotStateList), kolVar)) {
                    wpw wpwVarH = cqw.h();
                    shl shlVar = wpwVarH instanceof shl ? (shl) wpwVarH : null;
                    if (shlVar == null || (shlVarC = shlVar.C(null, null)) == null) {
                        k530.f("Cannot create a mutable snapshot of an read-only snapshot");
                        return null;
                    }
                    try {
                        wpw wpwVarJ = shlVarC.j();
                        try {
                            snapshotStateList.clear();
                            snapshotStateList.add(kolVar);
                            wpw.q(wpwVarJ);
                            shlVarC.w().A();
                            shlVarC.c();
                        } catch (Throwable th) {
                            wpw.q(wpwVarJ);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            shlVarC.c();
                            throw th3;
                        }
                    }
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!(((wtd) this.i) instanceof ttd)) {
                    ((pur) obj2).b.h(0.0f);
                }
                return Unit.a;
            case 3:
                wtd wtdVar = (wtd) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ctd) obj2).h.l(wtdVar);
                return Unit.a;
            case 4:
                ncr ncrVar = (ncr) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar5 = ((ktd) obj2).d;
                do {
                    value = e6xVar5.getValue();
                } while (!e6xVar5.k(value, ncrVar));
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function0) this.i).invoke();
                ((Function1) obj2).invoke(nwq.a);
                return Unit.a;
            case 6:
                Object obj4 = this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj4).a((FullProfilePhotoFragment) obj2);
                return Unit.a;
            case 7:
                ir5 ir5Var = (ir5) obj2;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                r2e r2eVar2 = (r2e) this.i;
                b6x b6xVar = r2eVar2.d;
                spu spuVar = r2eVar2.e;
                spuVar.getClass();
                String str = (String) spuVar.b.h("USER_DISPLAY_NAME");
                if (str != null) {
                    b6xVar.I4(new uxd(ir5Var, r2eVar2, str));
                }
                spuVar.getClass();
                String str2 = (String) spuVar.b.h("USER_PROFILE_URL");
                spuVar.getClass();
                String str3 = (String) spuVar.b.h("USER_PROFILE_PHOTO_FILE_PATH");
                if (str3 != null) {
                    a6jVar = new y5j(new File(str3));
                } else {
                    if (str2 != null) {
                        a6jVar = new a6j(str2);
                    } else {
                        b6jVar = null;
                    }
                    if (b6jVar != null) {
                        b6xVar.getClass();
                        e6xVar4 = b6xVar.c;
                        do {
                            value5 = e6xVar4.getValue();
                            s2eVarB9 = r2eVar2.U4();
                            s2eVarB9.getClass();
                        } while (!e6xVar4.k(value5, s2e.c(s2eVarB9, b6jVar, null, null, false, null, 30)));
                    }
                    b6xVar.getClass();
                    e6xVar = b6xVar.c;
                    while (true) {
                        value2 = e6xVar.getValue();
                        s2eVarB6 = r2eVar2.U4();
                        r2eVar = r2eVar2;
                        q2eVar = new q2e(0, r2eVar, r2e.class, "closeFullProfilePhoto", "closeFullProfilePhoto()V", 0, (byte) 0);
                        s2eVarB6.getClass();
                        if (e6xVar.k(value2, s2e.c(s2eVarB6, null, null, q2eVar, false, null, 27))) {
                            b6xVar.getClass();
                            e6xVar2 = b6xVar.c;
                            do {
                                value3 = e6xVar2.getValue();
                                s2eVarB7 = r2eVar.U4();
                                q2eVar2 = new q2e(0, r2eVar, r2e.class, "showOverflowMenu", "showOverflowMenu()V", 0, (byte) 1);
                                s2eVarB7.getClass();
                            } while (!e6xVar2.k(value3, s2e.c(s2eVarB7, null, null, null, false, q2eVar2, 15)));
                            spuVar.getClass();
                            bool = (Boolean) spuVar.b.h("IS_THIRD_PARTY");
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                                b6xVar.getClass();
                                e6xVar3 = b6xVar.c;
                                do {
                                    value4 = e6xVar3.getValue();
                                    s2eVarB8 = r2eVar.U4();
                                    s2eVarB8.getClass();
                                } while (!e6xVar3.k(value4, s2e.c(s2eVarB8, null, null, null, zBooleanValue, null, 23)));
                            }
                            return Unit.a;
                        }
                        r2eVar2 = r2eVar;
                    }
                }
                b6jVar = a6jVar;
                if (b6jVar != null) {
                    b6xVar.getClass();
                    e6xVar4 = b6xVar.c;
                    do {
                        value5 = e6xVar4.getValue();
                        s2eVarB9 = r2eVar2.U4();
                        s2eVarB9.getClass();
                    } while (!e6xVar4.k(value5, s2e.c(s2eVarB9, b6jVar, null, null, false, null, 30)));
                }
                b6xVar.getClass();
                e6xVar = b6xVar.c;
                while (true) {
                    value2 = e6xVar.getValue();
                    s2eVarB6 = r2eVar2.U4();
                    r2eVar = r2eVar2;
                    q2eVar = new q2e(0, r2eVar, r2e.class, "closeFullProfilePhoto", "closeFullProfilePhoto()V", 0, (byte) 0);
                    s2eVarB6.getClass();
                    if (e6xVar.k(value2, s2e.c(s2eVarB6, null, null, q2eVar, false, null, 27))) {
                        b6xVar.getClass();
                        e6xVar2 = b6xVar.c;
                        do {
                            value3 = e6xVar2.getValue();
                            s2eVarB7 = r2eVar.U4();
                            q2eVar2 = new q2e(0, r2eVar, r2e.class, "showOverflowMenu", "showOverflowMenu()V", 0, (byte) 1);
                            s2eVarB7.getClass();
                        } while (!e6xVar2.k(value3, s2e.c(s2eVarB7, null, null, null, false, q2eVar2, 15)));
                        spuVar.getClass();
                        bool = (Boolean) spuVar.b.h("IS_THIRD_PARTY");
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                            b6xVar.getClass();
                            e6xVar3 = b6xVar.c;
                            do {
                                value4 = e6xVar3.getValue();
                                s2eVarB8 = r2eVar.U4();
                                s2eVarB8.getClass();
                            } while (!e6xVar3.k(value4, s2e.c(s2eVarB8, null, null, null, zBooleanValue, null, 23)));
                        }
                        return Unit.a;
                    }
                    r2eVar2 = r2eVar;
                }
                break;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Function1 function1 = (Function1) obj2;
                if (((pce) this.i).j) {
                    function1.invoke(bhq.a);
                } else {
                    function1.invoke(ahq.a);
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function1) obj2).invoke(new h7e(1, (String) this.i, v7e.IndividualPhotoView));
                return Unit.a;
            case 10:
                k1p k1pVar = (k1p) this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((x0) obj2).z1(k1pVar);
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pce pceVar = (pce) obj2;
                ((u7e) this.i).a = ((kbe) pceVar.b.b.get(pceVar.d)).c;
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uhl uhlVar = (uhl) obj2;
                if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.valueOf(((ywh) this.i).h.b()));
                }
                return Unit.a;
            case 13:
                Object obj5 = this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj5).a((GdprEmailSignupFragment) obj2);
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                gke gkeVar = (gke) this.i;
                Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
                locale.getClass();
                gkeVar.o = new Geocoder((Context) obj2, locale);
                return Unit.a;
            case 15:
                lxm lxmVar = (lxm) this.i;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ene) obj2).c.l(lxmVar);
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    k1b k1bVar = new k1b(((File) this.i).getAbsolutePath());
                    double[] dArrJ = k1bVar.j();
                    Pair pair = dArrJ != null ? new Pair(new qt8(dArrJ[0]), new qt8(dArrJ[1])) : new Pair(null, null);
                    qt8 qt8Var = (qt8) pair.b;
                    qt8 qt8Var2 = (qt8) pair.c;
                    double d = k1bVar.d(-1.0d);
                    n3l n3lVar = d == -1.0d ? null : new n3l(d);
                    String strE = k1bVar.e("DateTime");
                    String strE2 = k1bVar.e("SubSecTime");
                    String strE3 = k1bVar.e("OffsetTime");
                    if (strE == null || !k1b.g0.matcher(strE).matches()) {
                        lValueOf = null;
                    } else {
                        ParsePosition parsePosition = new ParsePosition(0);
                        try {
                            Date date = k1b.R.parse(strE, parsePosition);
                            if (date == null && (date = k1b.S.parse(strE, parsePosition)) == null) {
                                lValueOf = null;
                            } else {
                                long time = date.getTime();
                                if (strE3 != null) {
                                    String strSubstring = strE3.substring(0, 1);
                                    int i = Integer.parseInt(strE3.substring(1, 3));
                                    int i2 = Integer.parseInt(strE3.substring(4, 6));
                                    if ((Marker.ANY_NON_NULL_MARKER.equals(strSubstring) || "-".equals(strSubstring)) && ServerSentEventKt.COLON.equals(strE3.substring(3, 4)) && i <= 14) {
                                        time += (long) (((i * 60) + i2) * 60000 * ("-".equals(strSubstring) ? 1 : -1));
                                    }
                                }
                                if (strE2 != null) {
                                    try {
                                        int iMin = Math.min(strE2.length(), 3);
                                        j = Long.parseLong(strE2.substring(0, iMin));
                                        while (iMin < 3) {
                                            j *= 10;
                                            iMin++;
                                        }
                                    } catch (NumberFormatException unused) {
                                        j = 0;
                                    }
                                    time += j;
                                }
                                lValueOf = Long.valueOf(time);
                            }
                            break;
                        } catch (IllegalArgumentException unused2) {
                        }
                    }
                    return new ape(qt8Var, qt8Var2, n3lVar, lValueOf);
                } catch (Exception e) {
                    tfj.k(((bpe) obj2).a.a(), "GetExifInfoUseCase", "Error parsing image file", e, null, null, 24);
                    return null;
                }
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((u1b) ((skd) this.i).c).a(((z67) obj2).c);
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ozq ozqVar = (ozq) ((anc) this.i).c;
                vie vieVar = (vie) obj2;
                ozqVar.f(aqe.d, String.valueOf(vieVar.b), kzq.Apply);
                ozqVar.f(bqe.d, String.valueOf(vieVar.c), kzq.Apply);
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ArrayList<List> arrayListR0 = CollectionsKt.R0((ArrayList) this.i, 900, 900, true);
                hqe hqeVar = (hqe) obj2;
                ArrayList arrayList = new ArrayList();
                for (List list : arrayListR0) {
                    dc8 dc8Var = hqeVar.a;
                    List list2 = list;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        phd.g(((v30) it.next()).a, arrayList2);
                    }
                    dc8Var.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append("\n            SELECT t._canonicalTrailId AS canonicalTrailId, t.name AS name,\n                   ta.areaName AS areaName, a.cityName AS cityName,\n                   a.regionName AS regionName, a.countryName AS countryName\n            FROM table_trail t\n            LEFT JOIN table_trail_area ta ON ta.canonicalTrailId = t._canonicalTrailId\n                AND ta._rowId IN (SELECT MAX(_rowId) FROM table_trail_area GROUP BY canonicalTrailId)\n            LEFT JOIN table_address a ON a.coordinateId = t.coordinateId\n                AND a._addressId IN (SELECT MAX(_addressId) FROM table_address GROUP BY coordinateId)\n            WHERE t._canonicalTrailId IN (");
                    p45.l(arrayList2.size(), sb);
                    sb.append(") AND t.name IS NOT NULL AND t.name != ''");
                    sb.append("\n");
                    sb.append("            ");
                    List<oj00> list3 = (List) khg.x0(dc8Var.a, true, false, new ej5(sb.toString(), arrayList2, b3));
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                    for (oj00 oj00Var : list3) {
                        arrayList3.add(new nj00(oj00Var.a, oj00Var.b, CollectionsKt.b0(w52.v(new String[]{oj00Var.c, oj00Var.d, oj00Var.e, oj00Var.f}), ServerSentEventKt.SPACE, null, null, null, 62)));
                    }
                    oz4.w(arrayList, arrayList3);
                }
                return arrayList;
            case 20:
                dte dteVar = (dte) obj2;
                s9 s9Var = dteVar.b;
                ujx ujxVar = (ujx) this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (ujxVar != null) {
                    if (ujxVar instanceof tjx) {
                        return (f3r) new ojd(dteVar, (byte) 9).invoke(s9Var.a.k);
                    }
                    if (ujxVar instanceof sjx) {
                        return (f3r) new cte((sjx) ujxVar, dteVar, b5).invoke(s9Var.a.k);
                    }
                }
                k530.a();
                return null;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((v78) ((b5i) ((skd) this.i).c)).t(((t60) obj2).f.d, true);
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hze hzeVar = (hze) this.i;
                Uri uri = (Uri) obj2;
                return new gct(hzeVar.c(uri, new y2e(hzeVar, uri, b4)));
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hze hzeVar2 = (hze) this.i;
                File file = (File) obj2;
                Uri uriFromFile = Uri.fromFile(file);
                uriFromFile.getClass();
                return new gct(hzeVar2.c(uriFromFile, new x6a(file, (byte) 4)));
            case 24:
                vhi vhiVar = (vhi) obj2;
                l2f l2fVar = (l2f) this.i;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e2f e2fVar = l2fVar.f;
                if (e2fVar != null) {
                    String str4 = e2fVar.a;
                    ofy ofyVar = (ofy) vhiVar.e;
                    daz dazVar = eaz.V0;
                    nfy[] nfyVarArr = {e3o.t};
                    dazVar.getClass();
                    caz cazVar = new caz(str4, nfyVarArr);
                    ofyVar.f(cazVar);
                    try {
                        new laz(ofyVar, cazVar).d.l("GpsStatusStateContainer", str4, e2fVar.b, luv.b(pfj.a));
                        ofyVar.c(cazVar);
                    } catch (Exception e2) {
                        ofyVar.e(cazVar);
                        throw e2;
                    }
                }
                ofy ofyVar2 = (ofy) vhiVar.e;
                caz cazVar2 = (caz) vhiVar.l;
                ofyVar2.f(cazVar2);
                try {
                    tfj.i(new laz(ofyVar2, cazVar2).d, "GpsStatusStateContainer", String.valueOf(l2fVar), null, 12);
                    ofyVar2.c(cazVar2);
                    return Unit.a;
                } catch (Exception e3) {
                    ofyVar2.e(cazVar2);
                    throw e3;
                }
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v6f v6fVar = (v6f) obj2;
                ((xje) this.i).j(v6fVar != null ? new lje(kf60.S(v6fVar)) : new lje(""));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                skd skdVar = (skd) this.i;
                hyo hyoVar = (hyo) obj2;
                y.h("GroupiePagingExceptionLogger", "Groupie paging error for group item: " + skdVar.p() + ", error: " + hyoVar.getMessage());
                FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) skdVar.d;
                firebaseCrashlytics.setCustomKey("GroupItemTag", skdVar.p());
                firebaseCrashlytics.recordException(new IndexOutOfBoundsException(hyoVar.getMessage()));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                GuidesLandingPageActivity guidesLandingPageActivity = (GuidesLandingPageActivity) obj2;
                Object obj6 = this.i;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                fff fffVar = (fff) obj6;
                if (fffVar != null) {
                    if (fffVar instanceof dff) {
                        v2y v2yVar = gn.a;
                        dff dffVar = (dff) fffVar;
                        long j2 = dffVar.a;
                        String str5 = dffVar.b;
                        int i3 = GuideActivity.C;
                        guidesLandingPageActivity.startActivity(fos.t(j2, guidesLandingPageActivity, str5));
                    } else if (fffVar instanceof eff) {
                        String string = guidesLandingPageActivity.getString(R.string.share_via);
                        String string2 = guidesLandingPageActivity.getString(R.string.guides_landing_share_message);
                        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(guidesLandingPageActivity.getString(R.string.base_sharing_url)).appendPath("guides");
                        builderAppendPath.getClass();
                        String string3 = builderAppendPath.build().toString();
                        string3.getClass();
                        d0f.V0(guidesLandingPageActivity, string, string2, string3, null, new c1(guidesLandingPageActivity, b2), bw2.m, 16);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                cof cofVar = (cof) this.i;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((vof) obj2).j.l(cofVar);
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((hz0) ((xme) this.i).b).b((sy0) obj2);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hkd(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hkd(Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
