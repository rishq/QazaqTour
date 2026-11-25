package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lvkj;", "Lw7l;", "Lwkj;", "lottie-compose_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class vkj extends w7l {
    public final int c;
    public final int d;

    public vkj(int i, int i2) {
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vkj)) {
            return false;
        }
        vkj vkjVar = (vkj) obj;
        return this.c == vkjVar.c && this.d == vkjVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + (Integer.hashCode(this.c) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        wkj wkjVar = new wkj();
        wkjVar.p = this.c;
        wkjVar.q = this.d;
        return wkjVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "Lottie Size";
        v52 v52Var = logVar.c;
        v52Var.c(Integer.valueOf(this.c), "width");
        v52Var.c(Integer.valueOf(this.d), "height");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        wkj wkjVar = (wkj) n7lVar;
        wkjVar.getClass();
        wkjVar.p = this.c;
        wkjVar.q = this.d;
    }

    public final String toString() {
        return fbu.e(this.c, this.d, "LottieAnimationSizeElement(width=", ", height=", ")");
    }
}
