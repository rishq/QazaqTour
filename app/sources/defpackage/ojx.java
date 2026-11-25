package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ojx extends m4w implements c6x {
    @Override // defpackage.c6x
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.i;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.j + ((long) ((int) ((q() + ((long) this.l)) - this.j)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void x(int i) {
        synchronized (this) {
            Object[] objArr = this.i;
            objArr.getClass();
            a(Integer.valueOf(((Number) objArr[((int) ((this.j + ((long) ((int) ((q() + ((long) this.l)) - this.j)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
