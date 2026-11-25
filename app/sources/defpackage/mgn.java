package defpackage;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mgn implements egh {
    public final Object a;
    public final List b;
    public final xvh c;

    public mgn(String str, Object obj) {
        obj.getClass();
        this.a = obj;
        this.b = y9a.b;
        this.c = myh.a(f2i.PUBLICATION, new sb1(str, this, (byte) 10));
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iY;
        emv descriptor = getDescriptor();
        zk5 zk5VarB = xh8Var.b(descriptor);
        if (!(zk5VarB instanceof q78) && (iY = zk5VarB.y(getDescriptor())) != -1) {
            throw new SerializationException(fbu.f(iY, "Unexpected index "));
        }
        Unit unit = Unit.a;
        zk5VarB.a(descriptor);
        return this.a;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return (emv) this.c.getValue();
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        obj.getClass();
        taaVar.b(getDescriptor()).a(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mgn(String str, Object obj, Annotation[] annotationArr) {
        this(str, obj);
        obj.getClass();
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.b = listAsList;
    }
}
