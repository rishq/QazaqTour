package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ewa extends jwa {
    public final int a;
    public final /* synthetic */ byte b;

    public ewa(int i, byte b) {
        this.b = b;
        this.a = i;
    }

    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        byte b = this.b;
        int i = this.a;
        switch (b) {
            case 0:
                return d0aVar2.E() == i;
            case 1:
                return d0aVar2.E() > i;
            default:
                return d0aVar != d0aVar2 && d0aVar2.E() < i;
        }
    }

    public final String toString() {
        byte b = this.b;
        int i = this.a;
        switch (b) {
            case 0:
                return String.format(":eq(%d)", Integer.valueOf(i));
            case 1:
                return String.format(":gt(%d)", Integer.valueOf(i));
            default:
                return String.format(":lt(%d)", Integer.valueOf(i));
        }
    }
}
