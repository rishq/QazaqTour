package com.google.ar.sceneform.rendering;

import defpackage.xlk;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class MaterialParameters {
    public final HashMap a = new HashMap();

    public void setBoolean(String str, boolean z) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setBoolean2(String str, boolean z, boolean z2) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setBoolean3(String str, boolean z, boolean z2, boolean z3) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setBoolean4(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setFloat(String str, float f) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setFloat2(String str, float f, float f2) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setFloat3(String str, float f, float f2, float f3) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setFloat4(String str, float f, float f2, float f3, float f4) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setInt(String str, int i) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setInt2(String str, int i, int i2) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setInt3(String str, int i, int i2, int i3) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setInt4(String str, int i, int i2, int i3, int i4) {
        xlk xlkVar = new xlk();
        xlkVar.b = str;
        this.a.put(str, xlkVar);
    }

    public void setTexture(String str, Texture texture) {
        this.a.put(str, new a(str, texture));
    }
}
