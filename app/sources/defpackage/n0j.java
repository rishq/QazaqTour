package defpackage;

import android.net.Uri;
import android.view.InputEvent;
import com.qazaqtour.invalid.localmunity.localfeed.search.ui.LocalFeedSearchFragment;
import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n0j extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0j(g2k g2kVar, qlo qloVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 9;
        this.k = g2kVar;
        this.l = qloVar;
        this.i = z;
    }

    private final Object b(Object obj) {
        uhl uhlVar = (uhl) this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            if (((List) uhlVar.getValue()).size() > 1) {
                nml nmlVar = (nml) ((List) uhlVar.getValue()).get(((List) uhlVar.getValue()).size() - 2);
                gbv gbvVar = (gbv) this.j;
                float fG = ((fqw) this.l).g();
                this.i = true;
                if (gbvVar.w0(fG, nmlVar, this) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                n0j n0jVar = new n0j(this.k, obj2, continuation, (byte) 0);
                n0jVar.j = obj;
                return n0jVar;
            case 1:
                return new n0j((skd) this.j, (sji) this.k, (to6) obj2, continuation, (byte) 1);
            case 2:
                return new n0j((g1s) this.j, continuation, (LocalFeedSearchFragment) this.k, (m4v) obj2);
            case 3:
                return new n0j((l8i) this.j, (qd9) this.k, (Function1) obj2, continuation, (byte) 3);
            case 4:
                return new n0j((mpj) this.j, (uhl) this.k, (hpj) obj2, continuation, (byte) 4);
            case 5:
                return new n0j((psj) this.j, (uhl) this.k, (uhl) obj2, continuation, (byte) 5);
            case 6:
                return new n0j((obk) this.j, (Point) this.k, (Function2) obj2, continuation, (byte) 6);
            case 7:
                return new n0j((gxj) this.j, (x8k) this.k, (k9d) obj2, continuation, (byte) 7);
            case 8:
                return new n0j((gxj) this.j, (List) this.k, (cf20) obj2, continuation, (byte) 8);
            case 9:
                n0j n0jVar2 = new n0j((g2k) this.k, (qlo) obj2, this.i, continuation);
                n0jVar2.j = obj;
                return n0jVar2;
            case 10:
                n0j n0jVar3 = new n0j((MapLayerMenuSheetFragment) obj2, continuation, (byte) 10);
                n0jVar3.j = obj;
                return n0jVar3;
            case 11:
                return new n0j((g4k) this.j, (r1r) this.k, (String) obj2, continuation, (byte) 11);
            case 12:
                return new n0j((ack) this.j, (khy) this.k, (khy) obj2, continuation, (byte) 12);
            case 13:
                return new n0j((rek) this.k, (MapView) obj2, continuation, HttpConstants.CR);
            case 14:
                return new n0j((sfk) this.j, (b40) this.k, (b40) obj2, continuation, (byte) 14);
            case 15:
                n0j n0jVar4 = new n0j(this.k, obj2, continuation, (byte) 15);
                n0jVar4.j = obj;
                return n0jVar4;
            case 16:
                n0j n0jVar5 = new n0j(this.k, obj2, continuation, (byte) 16);
                n0jVar5.j = obj;
                return n0jVar5;
            case 17:
                return new n0j((k3l) this.j, (List) this.k, (List) obj2, continuation, (byte) 17);
            case 18:
                return new n0j((uok) this.j, (Uri) this.k, (InputEvent) obj2, continuation, (byte) 18);
            case 19:
                n0j n0jVar6 = new n0j(this.k, obj2, continuation, (byte) 19);
                n0jVar6.j = obj;
                return n0jVar6;
            case 20:
                n0j n0jVar7 = new n0j(this.k, obj2, continuation, (byte) 20);
                n0jVar7.j = obj;
                return n0jVar7;
            case 21:
                n0j n0jVar8 = new n0j(this.k, obj2, continuation, (byte) 21);
                n0jVar8.j = obj;
                return n0jVar8;
            case 22:
                return new n0j((ijc) this.j, (gqh) this.k, (File) obj2, continuation, (byte) 22);
            case 23:
                return new n0j((e21) this.j, (Function1) this.k, (hqw) obj2, continuation, (byte) 23);
            case 24:
                n0j n0jVar9 = new n0j(this.k, obj2, continuation, (byte) 24);
                n0jVar9.j = obj;
                return n0jVar9;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                n0j n0jVar10 = new n0j((zt9) obj2, continuation, (byte) 25);
                n0jVar10.j = obj;
                return n0jVar10;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                n0j n0jVar11 = new n0j(this.k, obj2, continuation, (byte) 26);
                n0jVar11.j = obj;
                return n0jVar11;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new n0j((pp00) this.j, (sqw) this.k, (tgl) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new n0j((gbv) this.j, (uhl) this.k, (fqw) obj2, continuation, (byte) 28);
            default:
                n0j n0jVar12 = new n0j(this.k, obj2, continuation, (byte) 29);
                n0jVar12.j = obj;
                return n0jVar12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((n0j) create((fvp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((n0j) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((n0j) create((ybr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((n0j) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((n0j) create((y2r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((n0j) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((n0j) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((n0j) create((jqj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:322:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:325:0x07b7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x0247 -> B:112:0x024b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:321:0x07ab -> B:323:0x07af). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 2964
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n0j.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0j(g1s g1sVar, Continuation continuation, LocalFeedSearchFragment localFeedSearchFragment, m4v m4vVar) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = g1sVar;
        this.k = localFeedSearchFragment;
        this.l = m4vVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0j(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0j(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0j(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
    }
}
