package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t6 {
    public int a;
    public int b;
    public int c;

    public /* synthetic */ t6(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public boolean a(Integer num, Integer num2, Integer num3) {
        if (num != null && this.a != num.intValue()) {
            return false;
        }
        if (num2 == null || this.b == num2.intValue()) {
            return num3 == null || this.c == num3.intValue();
        }
        return false;
    }
}
