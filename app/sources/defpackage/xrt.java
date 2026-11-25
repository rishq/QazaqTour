package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xrt extends lwx implements Function2 {
    public ast h;
    public het i;
    public long j;
    public long k;
    public byte l;
    public final /* synthetic */ ast m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xrt(ast astVar, long j, Continuation continuation) {
        super(2, continuation);
        this.m = astVar;
        this.n = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new xrt(this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((xrt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d3  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object objA;
        long j;
        het hetVar;
        long j2;
        int iIntValue;
        vq10 vq10Var;
        long j3;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.l;
        long j4 = this.n;
        ast astVar = this.m;
        if (b == 0) {
            hzg.W(obj);
            b7j b7jVar = astVar.z;
            this.l = (byte) 1;
            objC = b7jVar.c(j4, this);
            if (objC != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
            objC = obj;
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = this.k;
            long j5 = this.j;
            het hetVar2 = this.i;
            ast astVar2 = this.h;
            hzg.W(obj);
            j = j5;
            hetVar = hetVar2;
            astVar = astVar2;
            objA = obj;
        }
        iIntValue = ((Number) objA).intValue();
        ynt yntVar = astVar.w;
        nht nhtVar = astVar.y;
        vnt vntVar = astVar.x;
        List list = (List) khg.x0(yntVar.a, true, false, new f9s(j2, (byte) 11));
        ynt yntVar2 = astVar.w;
        yntVar2.getClass();
        list.getClass();
        khg.x0(yntVar2.a, false, true, new lgt(yntVar2, list, (byte) 11));
        List list2 = (List) khg.x0(vntVar.a, true, false, new f9s(j2, (byte) 9));
        list2.getClass();
        khg.x0(vntVar.a, false, true, new lgt(vntVar, list2, (byte) 9));
        List list3 = (List) khg.x0(nhtVar.a, true, false, new f9s(j2, (byte) 7));
        list3.getClass();
        khg.x0(nhtVar.a, false, true, new lgt(nhtVar, list3, (byte) 3));
        if (iIntValue > 0) {
            long j6 = hetVar.a;
            vgt vgtVar = hetVar.c;
            long j7 = vgtVar.a;
            vq10Var = vgtVar.m;
            if (vq10Var != null) {
                j3 = vq10Var.a;
            } else {
                j3 = 0;
            }
            astVar.Y(new urt(j6, j, j7, j3, vrt.d));
        }
        return new Integer(0);
        het hetVar3 = (het) objC;
        if (hetVar3 != null) {
            long j8 = hetVar3.a;
            m7j m7jVar = astVar.A;
            this.h = astVar;
            this.i = hetVar3;
            this.j = j4;
            this.k = j8;
            this.l = (byte) 2;
            objA = m7jVar.a(j8, this);
            if (objA != vo6Var) {
                j = j4;
                hetVar = hetVar3;
                j2 = j8;
                iIntValue = ((Number) objA).intValue();
                ynt yntVar3 = astVar.w;
                nht nhtVar2 = astVar.y;
                vnt vntVar2 = astVar.x;
                List list4 = (List) khg.x0(yntVar3.a, true, false, new f9s(j2, (byte) 11));
                ynt yntVar4 = astVar.w;
                yntVar4.getClass();
                list4.getClass();
                khg.x0(yntVar4.a, false, true, new lgt(yntVar4, list4, (byte) 11));
                List list5 = (List) khg.x0(vntVar2.a, true, false, new f9s(j2, (byte) 9));
                list5.getClass();
                khg.x0(vntVar2.a, false, true, new lgt(vntVar2, list5, (byte) 9));
                List list6 = (List) khg.x0(nhtVar2.a, true, false, new f9s(j2, (byte) 7));
                list6.getClass();
                khg.x0(nhtVar2.a, false, true, new lgt(nhtVar2, list6, (byte) 3));
                if (iIntValue > 0) {
                    long j9 = hetVar.a;
                    vgt vgtVar2 = hetVar.c;
                    long j10 = vgtVar2.a;
                    vq10Var = vgtVar2.m;
                    if (vq10Var != null) {
                        j3 = vq10Var.a;
                    } else {
                        j3 = 0;
                    }
                    astVar.Y(new urt(j9, j, j10, j3, vrt.d));
                }
            }
            return vo6Var;
        }
        return new Integer(0);
    }
}
