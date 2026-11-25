package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xad {
    public int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;

    public final String toString() {
        StringBuilder sb = new StringBuilder("LayoutState{mAvailable=");
        sb.append(this.a);
        sb.append(", mFlexLinePosition=");
        sb.append(this.c);
        sb.append(", mPosition=");
        sb.append(this.d);
        sb.append(", mOffset=");
        sb.append(this.e);
        sb.append(", mScrollingOffset=");
        sb.append(this.f);
        sb.append(", mLastScrollDelta=");
        sb.append(this.g);
        sb.append(", mItemDirection=1, mLayoutDirection=");
        return rr4.p(sb, this.h, CoreConstants.CURLY_RIGHT);
    }
}
