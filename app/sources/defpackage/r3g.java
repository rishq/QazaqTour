package defpackage;

import java.io.IOException;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class r3g extends dey {
    public final /* synthetic */ byte e;
    public final /* synthetic */ v3g f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3g(String str, v3g v3gVar, int i, List list, boolean z) {
        super(str, true);
        this.e = (byte) 0;
        this.f = v3gVar;
        this.g = i;
    }

    @Override // defpackage.dey
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.l.getClass();
                try {
                    this.f.y.h(this.g, eta.CANCEL);
                    synchronized (this.f) {
                        this.f.A.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            case 1:
                this.f.l.getClass();
                try {
                    this.f.y.h(this.g, eta.CANCEL);
                    synchronized (this.f) {
                        this.f.A.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
            default:
                this.f.l.getClass();
                synchronized (this.f) {
                    this.f.A.remove(Integer.valueOf(this.g));
                    Unit unit = Unit.a;
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r3g(String str, v3g v3gVar, int i, Object obj, byte b) {
        super(str, true);
        this.e = b;
        this.f = v3gVar;
        this.g = i;
    }
}
