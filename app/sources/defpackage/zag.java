package defpackage;

import androidx.camera.core.ImageCaptureException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zag implements cqv {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zag(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.cqv
    public final void a(gqv gqvVar, dqv dqvVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dbg dbgVar = (dbg) obj;
                if (dbgVar.c() != null) {
                    oay oayVar = dbgVar.y;
                    oayVar.getClass();
                    egj.R();
                    oayVar.g = true;
                    y7t y7tVar = oayVar.e;
                    if (y7tVar != null) {
                        egj.R();
                        if (!y7tVar.d.c.isDone()) {
                            ImageCaptureException imageCaptureException = new ImageCaptureException("The request is aborted silently and retried.", null);
                            egj.R();
                            y7tVar.g = true;
                            ed4 ed4Var = y7tVar.i;
                            Objects.requireNonNull(ed4Var);
                            ed4Var.cancel(true);
                            y7tVar.e.b(imageCaptureException);
                            y7tVar.f.a(null);
                            y7tVar.b.d(y7tVar.a);
                        }
                    }
                    dbgVar.C(true);
                    String strE = dbgVar.e();
                    ebg ebgVar = (ebg) dbgVar.h;
                    ev2 ev2Var = dbgVar.i;
                    ev2Var.getClass();
                    aqv aqvVarD = dbgVar.D(strE, ebgVar, ev2Var);
                    dbgVar.w = aqvVarD;
                    Object[] objArr = {aqvVarD.c()};
                    ArrayList arrayList = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList.add(obj2);
                    dbgVar.B(Collections.unmodifiableList(arrayList));
                    dbgVar.p();
                    oay oayVar2 = dbgVar.y;
                    oayVar2.getClass();
                    egj.R();
                    oayVar2.g = false;
                    oayVar2.c();
                    break;
                }
                break;
            case 1:
                k3l k3lVar = (k3l) obj;
                k3lVar.d = k3lVar.g();
                qy3 qy3Var = (qy3) k3lVar.g;
                if (qy3Var != null) {
                    bz3 bz3Var = qy3Var.c;
                    try {
                        try {
                            if (((Boolean) dl5.G(new qy3(bz3Var, (byte) 3)).c.get()).booleanValue()) {
                                k3l k3lVar2 = bz3Var.C;
                                gqv gqvVar2 = (gqv) k3lVar2.d;
                                j3l j3lVar = (j3l) k3lVar2.e;
                                ev2 ev2Var2 = null;
                                bz3Var.d.execute(new ty3(bz3Var, bz3.x(k3lVar2), gqvVar2, j3lVar, ev2Var2, Collections.singletonList(oq10.METERING_REPEATING), (byte) 2));
                                break;
                            }
                        } catch (ExecutionException e) {
                            e = e;
                            rbc.i("Unable to check if MeteringRepeating is attached.", e);
                            return;
                        }
                    } catch (InterruptedException | ExecutionException e2) {
                        e = e2;
                    }
                }
                break;
            case 2:
                h4r h4rVar = (h4r) obj;
                if (h4rVar.c() != null) {
                    h4rVar.E((k4r) h4rVar.h, h4rVar.i);
                    h4rVar.p();
                    break;
                }
                break;
            default:
                Iterator it = ((eqv) obj).n.iterator();
                while (it.hasNext()) {
                    ((cqv) it.next()).a(gqvVar, dqvVar);
                }
                break;
        }
    }
}
