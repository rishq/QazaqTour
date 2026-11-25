package defpackage;

import androidx.recyclerview.widget.h;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class co8 {
    public h a;
    public h b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public co8(h hVar, h hVar2, int i, int i2, int i3, int i4) {
        this.a = hVar;
        this.b = hVar2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
        sb.append(this.a);
        sb.append(", newHolder=");
        sb.append(this.b);
        sb.append(", fromX=");
        sb.append(this.c);
        sb.append(", fromY=");
        sb.append(this.d);
        sb.append(", toX=");
        sb.append(this.e);
        sb.append(", toY=");
        return rr4.p(sb, this.f, CoreConstants.CURLY_RIGHT);
    }
}
