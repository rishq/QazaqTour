package com.google.ar.sceneform.rendering;

import defpackage.ylk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends ylk {
    public final Texture c;

    public a(String str, Texture texture) {
        this.b = str;
        this.c = texture;
    }

    @Override // defpackage.ylk
    /* JADX INFO: renamed from: a */
    public final ylk clone() {
        return new a(this.b, this.c);
    }
}
