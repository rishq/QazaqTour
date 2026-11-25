package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw3 implements aeh, Serializable, klh {
    public static final Object NO_RECEIVER = gw3.b;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient aeh reflected;
    private final String signature;

    public hw3(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.aeh
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.aeh
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public aeh compute() {
        aeh aehVar = this.reflected;
        if (aehVar != null) {
            return aehVar;
        }
        aeh aehVarComputeReflected = computeReflected();
        this.reflected = aehVarComputeReflected;
        return aehVarComputeReflected;
    }

    public abstract aeh computeReflected();

    @Override // defpackage.klh
    public GenericDeclaration findJavaDeclaration() {
        return oie.v(getOwner(), getSignature());
    }

    @Override // defpackage.zdh
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // defpackage.aeh
    public String getName() {
        return this.name;
    }

    public afh getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? tos.a.c(cls) : tos.a.b(cls);
    }

    @Override // defpackage.aeh
    public List<vfh> getParameters() {
        return getReflected().getParameters();
    }

    public aeh getReflected() {
        aeh aehVarCompute = compute();
        if (aehVarCompute != this) {
            return aehVarCompute;
        }
        throw new rmh();
    }

    @Override // defpackage.aeh
    public fgh getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.aeh, defpackage.lgh
    public List<igh> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.aeh
    public sgh getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.aeh
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.aeh
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.aeh
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.aeh, defpackage.dfh
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public hw3() {
        this(NO_RECEIVER, null, null, null, false);
    }
}
