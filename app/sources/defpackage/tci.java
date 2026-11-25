package defpackage;

import android.view.View;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tci {
    public nbo a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public tci() {
        c();
    }

    public final void a() {
        boolean z = this.d;
        nbo nboVar = this.a;
        this.c = z ? nboVar.g() : nboVar.j();
    }

    public final void b(View view, int i) {
        int iL = this.a.l();
        if (iL >= 0) {
            boolean z = this.d;
            nbo nboVar = this.a;
            if (z) {
                this.c = this.a.l() + nboVar.b(view);
            } else {
                this.c = nboVar.e(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        nbo nboVar2 = this.a;
        if (!z2) {
            int iE = nboVar2.e(view);
            int iJ = iE - this.a.j();
            this.c = iE;
            if (iJ > 0) {
                int iG = (this.a.g() - Math.min(0, (this.a.g() - iL) - this.a.b(view))) - (this.a.c(view) + iE);
                if (iG < 0) {
                    this.c -= Math.min(iJ, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (nboVar2.g() - iL) - this.a.b(view);
        this.c = this.a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.c - this.a.c(view);
            int iJ2 = this.a.j();
            int iMin = iC - (Math.min(this.a.e(view) - iJ2, 0) + iJ2);
            if (iMin < 0) {
                this.c = Math.min(iG2, -iMin) + this.c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = Level.ALL_INT;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.b);
        sb.append(", mCoordinate=");
        sb.append(this.c);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.d);
        sb.append(", mValid=");
        return fbu.n(sb, this.e, CoreConstants.CURLY_RIGHT);
    }
}
