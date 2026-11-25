package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import com.google.android.filament.Engine;
import com.google.android.filament.Material;
import com.google.android.filament.MaterialInstance;
import com.google.android.filament.gltfio.UbershaderProvider;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wlk {
    public final Engine a;
    public final Context b;
    public final to6 c;
    public final ArrayList d;
    public final ArrayList e;

    public wlk(Engine engine, Context context) {
        pi9 pi9Var = pi9.a;
        mj6 mj6VarJ = al6.J(yn8.b);
        engine.getClass();
        context.getClass();
        this.a = engine;
        this.b = context;
        this.c = mj6VarJ;
        new UbershaderProvider(engine);
        final byte b = 0;
        myh.b(new Function0(this) { // from class: vlk
            public final /* synthetic */ wlk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                wlk wlkVar = this.c;
                switch (b2) {
                    case 0:
                        return wlkVar.a("materials/opaque_colored.filamat");
                    case 1:
                        return wlkVar.a("materials/transparent_colored.filamat");
                    case 2:
                        return wlkVar.a("materials/opaque_textured.filamat");
                    case 3:
                        return wlkVar.a("materials/transparent_textured.filamat");
                    case 4:
                        return wlkVar.a("materials/image_texture.filamat");
                    case 5:
                        return wlkVar.a("materials/video_texture.filamat");
                    case 6:
                        return wlkVar.a("materials/video_texture_chroma_key.filamat");
                    case 7:
                        return wlkVar.a("materials/view_texture_lit.filamat");
                    default:
                        return wlkVar.a("materials/view_texture_unlit.filamat");
                }
            }
        });
        final byte b2 = 1;
        myh.b(new Function0(this) { // from class: vlk
            public final /* synthetic */ wlk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                wlk wlkVar = this.c;
                switch (b3) {
                    case 0:
                        return wlkVar.a("materials/opaque_colored.filamat");
                    case 1:
                        return wlkVar.a("materials/transparent_colored.filamat");
                    case 2:
                        return wlkVar.a("materials/opaque_textured.filamat");
                    case 3:
                        return wlkVar.a("materials/transparent_textured.filamat");
                    case 4:
                        return wlkVar.a("materials/image_texture.filamat");
                    case 5:
                        return wlkVar.a("materials/video_texture.filamat");
                    case 6:
                        return wlkVar.a("materials/video_texture_chroma_key.filamat");
                    case 7:
                        return wlkVar.a("materials/view_texture_lit.filamat");
                    default:
                        return wlkVar.a("materials/view_texture_unlit.filamat");
                }
            }
        });
        final byte b3 = 2;
        myh.b(new Function0(this) { // from class: vlk
            public final /* synthetic */ wlk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                wlk wlkVar = this.c;
                switch (b4) {
                    case 0:
                        return wlkVar.a("materials/opaque_colored.filamat");
                    case 1:
                        return wlkVar.a("materials/transparent_colored.filamat");
                    case 2:
                        return wlkVar.a("materials/opaque_textured.filamat");
                    case 3:
                        return wlkVar.a("materials/transparent_textured.filamat");
                    case 4:
                        return wlkVar.a("materials/image_texture.filamat");
                    case 5:
                        return wlkVar.a("materials/video_texture.filamat");
                    case 6:
                        return wlkVar.a("materials/video_texture_chroma_key.filamat");
                    case 7:
                        return wlkVar.a("materials/view_texture_lit.filamat");
                    default:
                        return wlkVar.a("materials/view_texture_unlit.filamat");
                }
            }
        });
        final byte b4 = 3;
        myh.b(new Function0(this) { // from class: vlk
            public final /* synthetic */ wlk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                wlk wlkVar = this.c;
                switch (b5) {
                    case 0:
                        return wlkVar.a("materials/opaque_colored.filamat");
                    case 1:
                        return wlkVar.a("materials/transparent_colored.filamat");
                    case 2:
                        return wlkVar.a("materials/opaque_textured.filamat");
                    case 3:
                        return wlkVar.a("materials/transparent_textured.filamat");
                    case 4:
                        return wlkVar.a("materials/image_texture.filamat");
                    case 5:
                        return wlkVar.a("materials/video_texture.filamat");
                    case 6:
                        return wlkVar.a("materials/video_texture_chroma_key.filamat");
                    case 7:
                        return wlkVar.a("materials/view_texture_lit.filamat");
                    default:
                        return wlkVar.a("materials/view_texture_unlit.filamat");
                }
            }
        });
        final byte b5 = 4;
        myh.b(new Function0(this) { // from class: vlk
            public final /* synthetic */ wlk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                wlk wlkVar = this.c;
                switch (b6) {
                    case 0:
                        return wlkVar.a("materials/opaque_colored.filamat");
                    case 1:
                        return wlkVar.a("materials/transparent_colored.filamat");
                    case 2:
                        return wlkVar.a("materials/opaque_textured.filamat");
                    case 3:
                        return wlkVar.a("materials/transparent_textured.filamat");
                    case 4:
                        return wlkVar.a("materials/image_texture.filamat");
                    case 5:
                        return wlkVar.a("materials/video_texture.filamat");
                    case 6:
                        return wlkVar.a("materials/video_texture_chroma_key.filamat");
                    case 7:
                        return wlkVar.a("materials/view_texture_lit.filamat");
                    default:
                        return wlkVar.a("materials/view_texture_unlit.filamat");
                }
            }
        });
        final byte b6 = 5;
        myh.b(new Function0(this) { // from class: vlk
            public final /* synthetic */ wlk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b6;
                wlk wlkVar = this.c;
                switch (b7) {
                    case 0:
                        return wlkVar.a("materials/opaque_colored.filamat");
                    case 1:
                        return wlkVar.a("materials/transparent_colored.filamat");
                    case 2:
                        return wlkVar.a("materials/opaque_textured.filamat");
                    case 3:
                        return wlkVar.a("materials/transparent_textured.filamat");
                    case 4:
                        return wlkVar.a("materials/image_texture.filamat");
                    case 5:
                        return wlkVar.a("materials/video_texture.filamat");
                    case 6:
                        return wlkVar.a("materials/video_texture_chroma_key.filamat");
                    case 7:
                        return wlkVar.a("materials/view_texture_lit.filamat");
                    default:
                        return wlkVar.a("materials/view_texture_unlit.filamat");
                }
            }
        });
        final byte b7 = 6;
        myh.b(new Function0(this) { // from class: vlk
            public final /* synthetic */ wlk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b8 = b7;
                wlk wlkVar = this.c;
                switch (b8) {
                    case 0:
                        return wlkVar.a("materials/opaque_colored.filamat");
                    case 1:
                        return wlkVar.a("materials/transparent_colored.filamat");
                    case 2:
                        return wlkVar.a("materials/opaque_textured.filamat");
                    case 3:
                        return wlkVar.a("materials/transparent_textured.filamat");
                    case 4:
                        return wlkVar.a("materials/image_texture.filamat");
                    case 5:
                        return wlkVar.a("materials/video_texture.filamat");
                    case 6:
                        return wlkVar.a("materials/video_texture_chroma_key.filamat");
                    case 7:
                        return wlkVar.a("materials/view_texture_lit.filamat");
                    default:
                        return wlkVar.a("materials/view_texture_unlit.filamat");
                }
            }
        });
        final byte b8 = 7;
        myh.b(new Function0(this) { // from class: vlk
            public final /* synthetic */ wlk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b9 = b8;
                wlk wlkVar = this.c;
                switch (b9) {
                    case 0:
                        return wlkVar.a("materials/opaque_colored.filamat");
                    case 1:
                        return wlkVar.a("materials/transparent_colored.filamat");
                    case 2:
                        return wlkVar.a("materials/opaque_textured.filamat");
                    case 3:
                        return wlkVar.a("materials/transparent_textured.filamat");
                    case 4:
                        return wlkVar.a("materials/image_texture.filamat");
                    case 5:
                        return wlkVar.a("materials/video_texture.filamat");
                    case 6:
                        return wlkVar.a("materials/video_texture_chroma_key.filamat");
                    case 7:
                        return wlkVar.a("materials/view_texture_lit.filamat");
                    default:
                        return wlkVar.a("materials/view_texture_unlit.filamat");
                }
            }
        });
        final byte b9 = 8;
        myh.b(new Function0(this) { // from class: vlk
            public final /* synthetic */ wlk c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b10 = b9;
                wlk wlkVar = this.c;
                switch (b10) {
                    case 0:
                        return wlkVar.a("materials/opaque_colored.filamat");
                    case 1:
                        return wlkVar.a("materials/transparent_colored.filamat");
                    case 2:
                        return wlkVar.a("materials/opaque_textured.filamat");
                    case 3:
                        return wlkVar.a("materials/transparent_textured.filamat");
                    case 4:
                        return wlkVar.a("materials/image_texture.filamat");
                    case 5:
                        return wlkVar.a("materials/video_texture.filamat");
                    case 6:
                        return wlkVar.a("materials/video_texture_chroma_key.filamat");
                    case 7:
                        return wlkVar.a("materials/view_texture_lit.filamat");
                    default:
                        return wlkVar.a("materials/view_texture_unlit.filamat");
                }
            }
        });
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final Material a(String str) throws IOException {
        AssetManager assets = this.b.getAssets();
        assets.getClass();
        InputStream inputStreamOpen = assets.open(str);
        inputStreamOpen.getClass();
        ByteBuffer byteBufferD = oie.D(inputStreamOpen);
        byteBufferD.getClass();
        Material materialBuild = new Material.Builder().payload(byteBufferD, byteBufferD.remaining()).build(this.a);
        materialBuild.getClass();
        this.d.add(materialBuild);
        return materialBuild;
    }

    public final void b() {
        Engine engine;
        al6.Z(this.c, null);
        ArrayList arrayList = this.e;
        Iterator it = CollectionsKt.M0(arrayList).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            engine = this.a;
            if (!zHasNext) {
                break;
            }
            MaterialInstance materialInstance = (MaterialInstance) it.next();
            materialInstance.getClass();
            if (arrayList.contains(materialInstance)) {
                engine.getClass();
                try {
                    ect ectVar = gct.c;
                    engine.destroyMaterialInstance(materialInstance);
                    Unit unit = Unit.a;
                } catch (Throwable unused) {
                    ect ectVar2 = gct.c;
                }
                arrayList.remove(materialInstance);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        for (Material material : CollectionsKt.M0(arrayList2)) {
            material.getClass();
            if (arrayList2.contains(material)) {
                MaterialInstance defaultInstance = material.getDefaultInstance();
                defaultInstance.getClass();
                engine.getClass();
                try {
                    ect ectVar3 = gct.c;
                    engine.destroyMaterialInstance(defaultInstance);
                    Unit unit2 = Unit.a;
                } catch (Throwable unused2) {
                    ect ectVar4 = gct.c;
                }
                try {
                    engine.destroyMaterial(material);
                    Unit unit3 = Unit.a;
                } catch (Throwable unused3) {
                    ect ectVar5 = gct.c;
                }
                arrayList2.remove(material);
            }
        }
        arrayList2.clear();
    }
}
