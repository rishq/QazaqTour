package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dz7 implements dor {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final p61 c;

    public /* synthetic */ dz7(p28 p28Var, p61 p61Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = p61Var;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        byte b2 = 1;
        p61 p61Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new wy7(p28Var, (zk60) p61Var, b2);
            case 1:
                return new wy7(p28Var, (lng) p61Var, (byte) 2);
            case 2:
                return new wy7(p28Var, (i550) p61Var, (byte) 3);
            case 3:
                anc ancVar = new anc(p28Var.d1(), (hm2) p28Var.U2.get());
                hni hniVar = new hni((u8h) ((p28) ((ko40) p61Var).c).p4.get(), (byte) 0);
                hm2 hm2Var = (hm2) p28Var.U2.get();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new eni(ancVar, hniVar, hm2Var, q0bVar, gifVar);
            case 4:
                return new rwi((pcz) p28Var.Q7.get(), (gvi) p28Var.a7.get(), (ofy) p28Var.c3.get(), p28Var.e1(), (hz0) p28Var.T2.get(), (kpe) ((y08) p61Var).D1.get());
            case 5:
                gw7 gw7Var = (gw7) p61Var;
                return new fhf(gw7Var.r().w((RecordingEditFragment) gw7Var.c, p28Var.a()), new vo5());
            case 6:
                return new r18(this, (byte) 1);
            case 7:
                return new wy7(p28Var, (i550) p61Var, (byte) 6);
            default:
                return new wy7(p28Var, (zk60) p61Var, (byte) 8);
        }
    }
}
