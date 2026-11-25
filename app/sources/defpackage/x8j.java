package defpackage;

import android.content.res.TypedArray;
import android.graphics.Color;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x8j extends unh implements Function1 {
    public final /* synthetic */ TypedArray h;
    public final /* synthetic */ float i;
    public final /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8j(TypedArray typedArray, float f, boolean z) {
        super(1);
        this.h = typedArray;
        this.i = f;
        this.j = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        d9j d9jVar = (d9j) obj;
        d9jVar.getClass();
        TypedArray typedArray = this.h;
        d9jVar.b = typedArray.getBoolean(51, false);
        d9jVar.c = typedArray.getBoolean(93, false);
        d9jVar.d = typedArray.getColor(92, Color.parseColor("#4A90E2"));
        d9jVar.e = typedArray.getDimension(94, this.i * 10.0f);
        d9jVar.f = typedArray.getBoolean(95, false);
        d9jVar.g = typedArray.getColor(50, Color.parseColor("#4d89cff0"));
        d9jVar.h = typedArray.getColor(49, Color.parseColor("#4d89cff0"));
        d9jVar.i = typedArray.getString(52);
        d9jVar.j = typedArray.getString(53);
        d9jVar.k = this.j;
        opr oprVar = opr.values()[typedArray.getInt(90, 0)];
        oprVar.getClass();
        d9jVar.l = oprVar;
        d9jVar.m = typedArray.getString(96);
        return Unit.a;
    }
}
