package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qxe {
    public final zfk a;

    public qxe(zfk zfkVar) {
        this.a = zfkVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        pxe pxeVar;
        b40 b40Var;
        if (yk6Var instanceof pxe) {
            pxeVar = (pxe) yk6Var;
            int i = pxeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pxeVar.j = i - Level.ALL_INT;
            } else {
                pxeVar = new pxe(this, yk6Var);
            }
        } else {
            pxeVar = new pxe(this, yk6Var);
        }
        Object objK0 = pxeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pxeVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            pxeVar.j = 1;
            zfk zfkVar = this.a;
            objK0 = ln1.K0(zfkVar.b, new ji1((Object) zfkVar, j, continuation, (byte) 14), pxeVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        zjk zjkVar = objK0 instanceof zjk ? (zjk) objK0 : null;
        if (zjkVar != null && (b40Var = zjkVar.a) != null) {
            Long l = new Long(b40Var.getTrailId());
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null) {
                return new v30(l.longValue());
            }
        }
        return null;
    }
}
