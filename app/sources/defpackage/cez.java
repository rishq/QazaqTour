package defpackage;

import android.content.Context;
import com.alltrails.alltrails.track.service.TrackRecorderService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cez implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrackRecorderService c;

    public /* synthetic */ cez(TrackRecorderService trackRecorderService, byte b) {
        this.b = b;
        this.c = trackRecorderService;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        TrackRecorderService trackRecorderService = this.c;
        switch (b) {
            case 0:
                pcz pczVar = trackRecorderService.r;
                if (pczVar == null) {
                    Intrinsics.l("trackRecorder");
                    throw null;
                }
                onw onwVar = pczVar.o0;
                pczVar.o0 = onw.a(onwVar, null, null, null, onwVar.d + 1, null, 23);
                return Unit.a;
            case 1:
                boolean z = TrackRecorderService.t;
                TrackRecorderService trackRecorderService2 = this.c;
                tfj.i(trackRecorderService2.a(), "TrackRecorderService", "instantiating notificationController", null, 12);
                t28 t28Var = trackRecorderService2.i;
                if (t28Var == null) {
                    Intrinsics.l("recordingNotificationViewControllerFactory");
                    throw null;
                }
                w7i w7iVarB = vbh.B((p8i) trackRecorderService2.b.c);
                vy7 vy7Var = t28Var.a;
                p28 p28Var = vy7Var.b;
                ko40 ko40Var = (ko40) vy7Var.d;
                s9 s9Var = (s9) p28Var.V2.get();
                wvh wvhVarA = il9.a(p28Var.R7);
                Context context = p28Var.c.b;
                yif yifVar = (yif) p28Var.y7.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                zt9 zt9VarP1 = p28Var.P1();
                hn hnVar = (hn) p28Var.P6.get();
                p28 p28Var2 = (p28) ko40Var.c;
                return new bhs(trackRecorderService2, w7iVarB, s9Var, wvhVarA, context, yifVar, ofyVar, zt9VarP1, hnVar, new p9b(p28Var2.c.b, (r110) p28Var2.lc.get()), new ez6((hgc) p28Var2.r3.get(), (byte) 8), p28Var.u1(), (r110) p28Var.lc.get(), new skd((yif) p28Var2.y7.get(), (s0o) p28Var2.N3.get(), p28Var2.m(), p28Var2.U0()));
            default:
                u28 u28Var = trackRecorderService.j;
                if (u28Var == null) {
                    Intrinsics.l("recordingAlertsControllerFactory");
                    throw null;
                }
                w7i w7iVarB2 = vbh.B((p8i) trackRecorderService.b.c);
                vy7 vy7Var2 = u28Var.a;
                p28 p28Var3 = vy7Var2.b;
                p28 p28Var4 = (p28) ((ko40) vy7Var2.d).c;
                return new b9s(w7iVarB2, p28Var3.c.b, (r110) p28Var3.lc.get(), (ip2) p28Var3.T7.get(), p28Var3.P1(), new ez6((hgc) p28Var4.r3.get(), (byte) 4), new mq50(new of8((ozq) p28Var4.u3.get(), (byte) 1), (yif) p28Var4.y7.get(), (r110) p28Var4.lc.get()), new lng((tfj) p28Var4.D2.get(), p28Var4.c.b), new mum((ozq) p28Var4.u3.get()), p28Var3.v1(), (tfj) p28Var3.D2.get());
        }
    }
}
