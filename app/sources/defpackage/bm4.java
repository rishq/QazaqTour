package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bm4 extends og1 implements sr4 {
    public static final AtomicLong y = new AtomicLong(0);
    public final ArrayList w;
    public final ArrayList x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm4(xs2 xs2Var) {
        super(xs2Var, y.incrementAndGet(), "circleAnnotation", am4.b);
        xs2Var.getClass();
        this.w = new ArrayList();
        this.x = new ArrayList();
        LinkedHashMap linkedHashMap = this.b;
        Boolean bool = Boolean.FALSE;
        linkedHashMap.put("circle-sort-key", bool);
        this.b.put("circle-blur", bool);
        this.b.put("circle-color", bool);
        this.b.put("circle-opacity", bool);
        this.b.put("circle-radius", bool);
        this.b.put("circle-stroke-color", bool);
        this.b.put("circle-stroke-opacity", bool);
        this.b.put("circle-stroke-width", bool);
        this.b.put("circle-color-use-theme", bool);
        this.b.put("circle-stroke-color-use-theme", bool);
    }

    @Override // defpackage.sr4
    public final ArrayList a() {
        return this.x;
    }

    @Override // defpackage.sr4
    public final ArrayList b() {
        return this.w;
    }
}
