package defpackage;

import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.coroutine.MapboxMapExtKt;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n8d extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n8d(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                n8d n8dVar = new n8d(3, continuation, (byte) 0);
                n8dVar.j = addVar;
                n8dVar.k = obj2;
                return n8dVar.invokeSuspend(Unit.a);
            case 1:
                n8d n8dVar2 = new n8d(3, continuation, (byte) 1);
                n8dVar2.j = addVar;
                n8dVar2.k = obj2;
                return n8dVar2.invokeSuspend(Unit.a);
            case 2:
                n8d n8dVar3 = new n8d(3, continuation, (byte) 2);
                n8dVar3.j = addVar;
                n8dVar3.k = obj2;
                return n8dVar3.invokeSuspend(Unit.a);
            case 3:
                n8d n8dVar4 = new n8d(3, continuation, (byte) 3);
                n8dVar4.j = addVar;
                n8dVar4.k = obj2;
                return n8dVar4.invokeSuspend(Unit.a);
            case 4:
                n8d n8dVar5 = new n8d(3, continuation, (byte) 4);
                n8dVar5.j = addVar;
                n8dVar5.k = obj2;
                return n8dVar5.invokeSuspend(Unit.a);
            case 5:
                n8d n8dVar6 = new n8d(3, continuation, (byte) 5);
                n8dVar6.j = addVar;
                n8dVar6.k = obj2;
                return n8dVar6.invokeSuspend(Unit.a);
            case 6:
                n8d n8dVar7 = new n8d(3, continuation, (byte) 6);
                n8dVar7.j = addVar;
                n8dVar7.k = obj2;
                return n8dVar7.invokeSuspend(Unit.a);
            case 7:
                n8d n8dVar8 = new n8d(3, continuation, (byte) 7);
                n8dVar8.j = addVar;
                n8dVar8.k = obj2;
                return n8dVar8.invokeSuspend(Unit.a);
            case 8:
                n8d n8dVar9 = new n8d(3, continuation, (byte) 8);
                n8dVar9.j = addVar;
                n8dVar9.k = obj2;
                return n8dVar9.invokeSuspend(Unit.a);
            case 9:
                n8d n8dVar10 = new n8d(3, continuation, (byte) 9);
                n8dVar10.j = addVar;
                n8dVar10.k = obj2;
                return n8dVar10.invokeSuspend(Unit.a);
            case 10:
                n8d n8dVar11 = new n8d(3, continuation, (byte) 10);
                n8dVar11.j = addVar;
                n8dVar11.k = obj2;
                return n8dVar11.invokeSuspend(Unit.a);
            case 11:
                n8d n8dVar12 = new n8d(3, continuation, (byte) 11);
                n8dVar12.j = addVar;
                n8dVar12.k = obj2;
                return n8dVar12.invokeSuspend(Unit.a);
            case 12:
                n8d n8dVar13 = new n8d(3, continuation, (byte) 12);
                n8dVar13.j = addVar;
                n8dVar13.k = obj2;
                return n8dVar13.invokeSuspend(Unit.a);
            case 13:
                n8d n8dVar14 = new n8d(3, continuation, HttpConstants.CR);
                n8dVar14.j = addVar;
                n8dVar14.k = obj2;
                return n8dVar14.invokeSuspend(Unit.a);
            case 14:
                n8d n8dVar15 = new n8d(3, continuation, (byte) 14);
                n8dVar15.j = addVar;
                n8dVar15.k = obj2;
                return n8dVar15.invokeSuspend(Unit.a);
            case 15:
                n8d n8dVar16 = new n8d(3, continuation, (byte) 15);
                n8dVar16.j = addVar;
                n8dVar16.k = obj2;
                return n8dVar16.invokeSuspend(Unit.a);
            case 16:
                n8d n8dVar17 = new n8d(3, continuation, (byte) 16);
                n8dVar17.j = addVar;
                n8dVar17.k = obj2;
                return n8dVar17.invokeSuspend(Unit.a);
            default:
                n8d n8dVar18 = new n8d(3, continuation, (byte) 17);
                n8dVar18.j = addVar;
                n8dVar18.k = obj2;
                return n8dVar18.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ycd sourceDataLoadedEvents;
        ycd styleImageMissingEvents;
        ycd styleImageRemoveUnusedEvents;
        ycd renderFrameStartedEvents;
        ycd renderFrameFinishedEvents;
        ycd resourceRequestEvents;
        ycd mapLoadedEvents;
        ycd mapLoadingErrorEvents;
        ycd styleLoadedEvents;
        ycd styleDataLoadedEvents;
        ycd cameraChangedEvents;
        ycd cameraChangedCoalescedEvents;
        ycd mapIdleEvents;
        ycd sourceAddedEvents;
        ycd sourceRemovedEvents;
        byte b = this.h;
        ycd ycdVar = w9a.b;
        switch (b) {
            case 0:
                add addVar = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    e6x e6xVar = ((uad) obj2).c.a;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, e6xVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    add addVar2 = this.j;
                    MapboxMap mapboxMap = (MapboxMap) this.k;
                    if (mapboxMap != null && (sourceDataLoadedEvents = MapboxMapExtKt.getSourceDataLoadedEvents(mapboxMap)) != null) {
                        ycdVar = sourceDataLoadedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar2, ycdVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    add addVar3 = this.j;
                    MapboxMap mapboxMap2 = (MapboxMap) this.k;
                    if (mapboxMap2 != null && (styleImageMissingEvents = MapboxMapExtKt.getStyleImageMissingEvents(mapboxMap2)) != null) {
                        ycdVar = styleImageMissingEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar3, ycdVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    add addVar4 = this.j;
                    MapboxMap mapboxMap3 = (MapboxMap) this.k;
                    if (mapboxMap3 != null && (styleImageRemoveUnusedEvents = MapboxMapExtKt.getStyleImageRemoveUnusedEvents(mapboxMap3)) != null) {
                        ycdVar = styleImageRemoveUnusedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar4, ycdVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    add addVar5 = this.j;
                    MapboxMap mapboxMap4 = (MapboxMap) this.k;
                    if (mapboxMap4 != null && (renderFrameStartedEvents = MapboxMapExtKt.getRenderFrameStartedEvents(mapboxMap4)) != null) {
                        ycdVar = renderFrameStartedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar5, ycdVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    add addVar6 = this.j;
                    MapboxMap mapboxMap5 = (MapboxMap) this.k;
                    if (mapboxMap5 != null && (renderFrameFinishedEvents = MapboxMapExtKt.getRenderFrameFinishedEvents(mapboxMap5)) != null) {
                        ycdVar = renderFrameFinishedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar6, ycdVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    add addVar7 = this.j;
                    MapboxMap mapboxMap6 = (MapboxMap) this.k;
                    if (mapboxMap6 != null && (resourceRequestEvents = MapboxMapExtKt.getResourceRequestEvents(mapboxMap6)) != null) {
                        ycdVar = resourceRequestEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar7, ycdVar, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    add addVar8 = this.j;
                    MapboxMap mapboxMap7 = (MapboxMap) this.k;
                    if (mapboxMap7 != null && (mapLoadedEvents = MapboxMapExtKt.getMapLoadedEvents(mapboxMap7)) != null) {
                        ycdVar = mapLoadedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar8, ycdVar, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    add addVar9 = this.j;
                    MapboxMap mapboxMap8 = (MapboxMap) this.k;
                    if (mapboxMap8 != null && (mapLoadingErrorEvents = MapboxMapExtKt.getMapLoadingErrorEvents(mapboxMap8)) != null) {
                        ycdVar = mapLoadingErrorEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar9, ycdVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    add addVar10 = this.j;
                    MapboxMap mapboxMap9 = (MapboxMap) this.k;
                    if (mapboxMap9 != null && (styleLoadedEvents = MapboxMapExtKt.getStyleLoadedEvents(mapboxMap9)) != null) {
                        ycdVar = styleLoadedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar10, ycdVar, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    add addVar11 = this.j;
                    MapboxMap mapboxMap10 = (MapboxMap) this.k;
                    if (mapboxMap10 != null && (styleDataLoadedEvents = MapboxMapExtKt.getStyleDataLoadedEvents(mapboxMap10)) != null) {
                        ycdVar = styleDataLoadedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar11, ycdVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    add addVar12 = this.j;
                    MapboxMap mapboxMap11 = (MapboxMap) this.k;
                    if (mapboxMap11 != null && (cameraChangedEvents = MapboxMapExtKt.getCameraChangedEvents(mapboxMap11)) != null) {
                        ycdVar = cameraChangedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar12, ycdVar, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    add addVar13 = this.j;
                    MapboxMap mapboxMap12 = (MapboxMap) this.k;
                    if (mapboxMap12 != null && (cameraChangedCoalescedEvents = MapboxMapExtKt.getCameraChangedCoalescedEvents(mapboxMap12)) != null) {
                        ycdVar = cameraChangedCoalescedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar13, ycdVar, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    add addVar14 = this.j;
                    MapboxMap mapboxMap13 = (MapboxMap) this.k;
                    if (mapboxMap13 != null && (mapIdleEvents = MapboxMapExtKt.getMapIdleEvents(mapboxMap13)) != null) {
                        ycdVar = mapIdleEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar14, ycdVar, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    add addVar15 = this.j;
                    MapboxMap mapboxMap14 = (MapboxMap) this.k;
                    if (mapboxMap14 != null && (sourceAddedEvents = MapboxMapExtKt.getSourceAddedEvents(mapboxMap14)) != null) {
                        ycdVar = sourceAddedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar15, ycdVar, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    add addVar16 = this.j;
                    MapboxMap mapboxMap15 = (MapboxMap) this.k;
                    if (mapboxMap15 != null && (sourceRemovedEvents = MapboxMapExtKt.getSourceRemovedEvents(mapboxMap15)) != null) {
                        ycdVar = sourceRemovedEvents;
                    }
                    this.i = true;
                    if (uq50.B(addVar16, ycdVar, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                add addVar17 = this.j;
                Object obj3 = this.k;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar17, (ycd) obj3, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar18 = this.j;
                Object obj4 = this.k;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar18, (ycd) obj4, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
