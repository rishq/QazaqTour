package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ylk implements Cloneable {
    public String b;

    @Override // 
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ylk clone() {
        try {
            return (ylk) super.clone();
        } catch (CloneNotSupportedException e) {
            k530.h(e);
            return null;
        }
    }
}
