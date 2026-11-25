package defpackage;

import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y3k extends lwx implements y3e {
    public /* synthetic */ List h;
    public /* synthetic */ bsh i;
    public final /* synthetic */ g4k j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3k(g4k g4kVar, Continuation continuation) {
        super(3, continuation);
        this.j = g4kVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        y3k y3kVar = new y3k(this.j, (Continuation) obj3);
        y3kVar.h = (List) obj;
        y3kVar.i = (bsh) obj2;
        return y3kVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ith fthVar;
        List list = this.h;
        bsh bshVar = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        List<p43> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (p43 p43Var : list2) {
            int i = tsy.e;
            y50 y50Var = p43Var.a;
            tsy tsyVarN = shj.N(y50Var);
            g4k g4kVar = this.j;
            MapOptionsArgs.MapTypeArgs mapTypeArgs = g4kVar.d.e;
            String str = mapTypeArgs.c;
            boolean z = mapTypeArgs.b != null && y50Var.isDownloadable();
            String layerUid = y50Var.getLayerUid();
            List list3 = bshVar.c;
            layerUid.getClass();
            boolean zEquals = layerUid.equals(y50.AllTrails.getLayerUid());
            boolean z2 = bshVar.d;
            vn9 vn9VarE0 = tn9.a;
            if (!z2) {
                k9p k9pVar = bshVar.b;
                if ((k9pVar instanceof i9p) && zEquals) {
                    vn9VarE0 = yg8.e0(((i9p) k9pVar).b);
                } else if (list3.isEmpty() || !zEquals) {
                    vn9 vn9Var = (vn9) bshVar.a.get(layerUid);
                    if (vn9Var != null) {
                        vn9VarE0 = vn9Var;
                    }
                } else {
                    vn9VarE0 = yg8.e0(((l22) CollectionsKt.U(list3)).b);
                }
            }
            boolean zIsConnected = g4kVar.g.isConnected();
            i1r i1rVar = p43Var.b;
            str.getClass();
            int i2 = tsyVarN.d;
            String str2 = tsyVarN.a;
            Integer num = tsyVarN.c;
            int i3 = tsyVarN.b;
            n3x n3xVar = new n3x(i2);
            jba gbaVar = z ? new gba(new pm9(vn9VarE0, vn9VarE0)) : iba.a;
            boolean zF = Intrinsics.f(str2, str);
            ipe hpeVar = gpe.a;
            if (zF) {
                bpy bpyVar = new bpy(i3);
                bpy bpyVar2 = new bpy(i3);
                uiy uiyVar = uiy.Size100;
                bpy bpyVar3 = num != null ? new bpy(num.intValue()) : null;
                if (i1rVar != null) {
                    hpeVar = new hpe(i1rVar);
                }
                fthVar = new fth((o3x) n3xVar, (cpy) bpyVar, (cpy) bpyVar2, (cpy) bpyVar3, uiyVar, gbaVar, false, (gth) null, false, false, false, 0, hpeVar, 2432);
            } else if (zIsConnected || (vn9VarE0 instanceof pn9)) {
                bpy bpyVar4 = new bpy(i3);
                bpy bpyVar5 = new bpy(i3);
                uiy uiyVar2 = uiy.Size100;
                bpy bpyVar6 = num != null ? new bpy(num.intValue()) : null;
                if (i1rVar != null) {
                    hpeVar = new hpe(i1rVar);
                }
                fthVar = new dth((o3x) n3xVar, (cpy) bpyVar4, (cpy) bpyVar5, (cpy) bpyVar6, uiyVar2, gbaVar, false, (gth) null, false, false, false, 0, hpeVar, 2432);
            } else {
                bpy bpyVar7 = new bpy(i3);
                bpy bpyVar8 = new bpy(i3);
                uiy uiyVar3 = uiy.Size100;
                bpy bpyVar9 = num != null ? new bpy(num.intValue()) : null;
                if (i1rVar != null) {
                    hpeVar = new hpe(i1rVar);
                }
                fthVar = new eth((o3x) n3xVar, (cpy) bpyVar7, (cpy) bpyVar8, (cpy) bpyVar9, uiyVar3, gbaVar, false, (gth) null, false, false, false, 0, hpeVar, 2432);
            }
            arrayList.add(new z33(fthVar, str2));
        }
        return new Pair(arrayList, bshVar);
    }
}
