package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alltrails.alltrails.community.localfeed.search.ui.LocalFeedSearchFragment;
import com.alltrails.alltrails.track.recorder.LiveShareNotificationService;
import com.alltrails.alltrails.ui.trail.flyovers.ui.b;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class snc extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ snc(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                snc sncVar = new snc(obj3, obj2, continuation, (byte) 0);
                sncVar.i = obj;
                return sncVar;
            case 1:
                return new snc((dxc) this.i, (String) obj3, (JSONArray) obj2, continuation, (byte) 1);
            case 2:
                snc sncVar2 = new snc(continuation, obj3, obj2, (byte) 2);
                sncVar2.i = obj;
                return sncVar2;
            case 3:
                return new snc((b) this.i, (hjd) obj3, (f04) obj2, continuation, (byte) 3);
            case 4:
                snc sncVar3 = new snc(obj3, obj2, continuation, (byte) 4);
                sncVar3.i = obj;
                return sncVar3;
            case 5:
                snc sncVar4 = new snc(obj3, obj2, continuation, (byte) 5);
                sncVar4.i = obj;
                return sncVar4;
            case 6:
                return new snc((skd) this.i, (List) obj3, (vie) obj2, continuation, (byte) 6);
            case 7:
                return new snc((List) this.i, (CameraOptions) obj3, (MapboxMap) obj2, continuation, (byte) 7);
            case 8:
                return new snc((vge) this.i, (List) obj3, (uue) obj2, continuation, (byte) 8);
            case 9:
                return new snc((hhf) this.i, (Bundle) obj3, (hti) obj2, continuation, (byte) 9);
            case 10:
                return new snc((hqw) this.i, (hqw) obj3, (uhl) obj2, continuation, (byte) 10);
            case 11:
                return new snc((ysf) this.i, (Function0) obj3, (w5x) obj2, continuation, (byte) 11);
            case 12:
                return new snc((Context) this.i, (kvw) obj3, (xme) obj2, continuation, (byte) 12);
            case 13:
                return new snc((xme) this.i, (p12) obj3, (ogk) obj2, continuation, HttpConstants.CR);
            case 14:
                return new snc((WeakReference) this.i, (pv5) obj3, (String) obj2, continuation, (byte) 14);
            case 15:
                return new snc((uhl) this.i, (fbi) obj3, (uhl) obj2, continuation, (byte) 15);
            case 16:
                snc sncVar5 = new snc(obj3, obj2, continuation, (byte) 16);
                sncVar5.i = obj;
                return sncVar5;
            case 17:
                return new snc((Intent) this.i, (Context) obj3, (LiveShareNotificationService) obj2, continuation, (byte) 17);
            case 18:
                snc sncVar6 = new snc(obj3, obj2, continuation, (byte) 18);
                sncVar6.i = obj;
                return sncVar6;
            case 19:
                return new snc((LocalFeedSearchFragment) this.i, (vmd) obj3, (uhl) obj2, continuation, (byte) 19);
            case 20:
                snc sncVar7 = new snc(continuation, obj3, obj2, (byte) 20);
                sncVar7.i = obj;
                return sncVar7;
            case 21:
                snc sncVar8 = new snc(obj3, obj2, continuation, (byte) 21);
                sncVar8.i = obj;
                return sncVar8;
            case 22:
                snc sncVar9 = new snc(obj3, obj2, continuation, (byte) 22);
                sncVar9.i = obj;
                return sncVar9;
            case 23:
                return new snc((mpj) this.i, (uhl) obj3, (hpj) obj2, continuation, (byte) 23);
            case 24:
                return new snc((yb2) this.i, (hpj) obj3, (MapView) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                snc sncVar10 = new snc(obj3, obj2, continuation, (byte) 25);
                sncVar10.i = obj;
                return sncVar10;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                snc sncVar11 = new snc(obj3, obj2, continuation, (byte) 26);
                sncVar11.i = obj;
                return sncVar11;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                snc sncVar12 = new snc(obj3, obj2, continuation, (byte) 27);
                sncVar12.i = obj;
                return sncVar12;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                snc sncVar13 = new snc(obj3, obj2, continuation, (byte) 28);
                sncVar13.i = obj;
                return sncVar13;
            default:
                snc sncVar14 = new snc(obj3, obj2, continuation, (byte) 29);
                sncVar14.i = obj;
                return sncVar14;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((snc) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((snc) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((snc) create((pwo) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((snc) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((snc) create((kki) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((snc) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((snc) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((snc) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((snc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((snc) create((pwo) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x02cd, code lost:
    
        if ((r0 instanceof defpackage.f5j) != false) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v20 */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws org.json.JSONException, com.alltrails.alltrails.util.debugdrawer.loglevel.UnsupportedLogLevelException {
        /*
            Method dump skipped, instruction units count: 2636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.snc.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ snc(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ snc(Continuation continuation, Object obj, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }
}
