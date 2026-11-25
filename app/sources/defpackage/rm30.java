package defpackage;

import bo.p000app.b6;
import bo.p000app.c3;
import bo.p000app.d5;
import bo.p000app.f5;
import bo.p000app.g1;
import bo.p000app.h1;
import bo.p000app.i6;
import bo.p000app.k6;
import bo.p000app.l3;
import bo.p000app.m5;
import bo.p000app.q0;
import bo.p000app.q1;
import bo.p000app.s0;
import bo.p000app.x;
import bo.p000app.y;
import bo.p000app.z0;
import bo.p000app.z4;
import bo.p000app.z5;
import com.braze.events.IEventSubscriber;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rm30 implements IEventSubscriber {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z0 b;

    public /* synthetic */ rm30(z0 z0Var, byte b) {
        this.a = b;
        this.b = z0Var;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) {
        byte b = this.a;
        z0 z0Var = this.b;
        switch (b) {
            case 0:
                z0.a(z0Var, (z4) obj);
                break;
            case 1:
                z0.a(z0Var, (x) obj);
                break;
            case 2:
                z0.a(z0Var, (y) obj);
                break;
            case 3:
                z0.a(z0Var, (q0) obj);
                break;
            case 4:
                z0.a(z0Var, (q1) obj);
                break;
            case 5:
                z0.a(z0Var, (k6) obj);
                break;
            case 6:
                z0.a(z0Var, (i6) obj);
                break;
            case 7:
                z0.a(z0Var, (z5) obj);
                break;
            case 8:
                z0.a(z0Var, (d5) obj);
                break;
            case 9:
                z0.a(z0Var, (m5) obj);
                break;
            case 10:
                z0.a(z0Var, (h1) obj);
                break;
            case 11:
                z0.a(z0Var, (f5) obj);
                break;
            case 12:
                z0.a(z0Var, (g1) obj);
                break;
            case 13:
                z0.a(z0Var, (l3) obj);
                break;
            case 14:
                z0.a(z0Var, (s0) obj);
                break;
            case 15:
                z0.a(z0Var, (b6) obj);
                break;
            default:
                z0.a(z0Var, (c3) obj);
                break;
        }
    }
}
