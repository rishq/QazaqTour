package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kb0 implements a9h {
    public final /* synthetic */ byte a;

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        switch (this.a) {
        }
        return a9h.class;
    }

    @Override // defpackage.a9h
    public final /* synthetic */ String discriminator() {
        switch (this.a) {
            case 0:
                return "component_type";
            case 1:
                return "sectionType";
            case 2:
                return "sectionType";
            case 3:
                return "sectionType";
            case 4:
                return "sectionType";
            case 5:
                return "sectionType";
            case 6:
                return "sectionType";
            default:
                return "sectionType";
        }
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                return (obj instanceof a9h) && "component_type".equals(((a9h) obj).discriminator());
            case 1:
                return (obj instanceof a9h) && "sectionType".equals(((a9h) obj).discriminator());
            case 2:
                return (obj instanceof a9h) && "sectionType".equals(((a9h) obj).discriminator());
            case 3:
                return (obj instanceof a9h) && "sectionType".equals(((a9h) obj).discriminator());
            case 4:
                return (obj instanceof a9h) && "sectionType".equals(((a9h) obj).discriminator());
            case 5:
                return (obj instanceof a9h) && "sectionType".equals(((a9h) obj).discriminator());
            case 6:
                return (obj instanceof a9h) && "sectionType".equals(((a9h) obj).discriminator());
            default:
                return (obj instanceof a9h) && "sectionType".equals(((a9h) obj).discriminator());
        }
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        switch (this.a) {
            case 0:
                return 2073937496;
            case 1:
                return 141787355;
            case 2:
                return 141787355;
            case 3:
                return 141787355;
            case 4:
                return 141787355;
            case 5:
                return 141787355;
            case 6:
                return 141787355;
            default:
                return 141787355;
        }
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        switch (this.a) {
            case 0:
                return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=component_type)";
            case 1:
                return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=sectionType)";
            case 2:
                return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=sectionType)";
            case 3:
                return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=sectionType)";
            case 4:
                return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=sectionType)";
            case 5:
                return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=sectionType)";
            case 6:
                return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=sectionType)";
            default:
                return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=sectionType)";
        }
    }
}
