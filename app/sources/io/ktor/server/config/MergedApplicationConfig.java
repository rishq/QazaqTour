package io.ktor.server.config;

import defpackage.jz4;
import defpackage.myh;
import defpackage.nuv;
import defpackage.rjk;
import defpackage.xvh;
import defpackage.y9a;
import io.ktor.server.config.MergedApplicationConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006*\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R!\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\u0018¨\u0006&"}, d2 = {"Lio/ktor/server/config/MergedApplicationConfig;", "Lio/ktor/server/config/ApplicationConfig;", "first", "second", "<init>", "(Lio/ktor/server/config/ApplicationConfig;Lio/ktor/server/config/ApplicationConfig;)V", "", "", "", "other", "merge", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "path", "Lio/ktor/server/config/ApplicationConfigValue;", "property", "(Ljava/lang/String;)Lio/ktor/server/config/ApplicationConfigValue;", "propertyOrNull", "config", "(Ljava/lang/String;)Lio/ktor/server/config/ApplicationConfig;", "", "configList", "(Ljava/lang/String;)Ljava/util/List;", "", "keys", "()Ljava/util/Set;", "toMap", "()Ljava/util/Map;", "Lio/ktor/server/config/ApplicationConfig;", "getFirst", "()Lio/ktor/server/config/ApplicationConfig;", "getSecond", "firstKeys$delegate", "Lxvh;", "getFirstKeys", "firstKeys", "secondKeys$delegate", "getSecondKeys", "secondKeys", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MergedApplicationConfig implements ApplicationConfig {
    private final ApplicationConfig first;

    /* JADX INFO: renamed from: firstKeys$delegate, reason: from kotlin metadata */
    private final xvh firstKeys;
    private final ApplicationConfig second;

    /* JADX INFO: renamed from: secondKeys$delegate, reason: from kotlin metadata */
    private final xvh secondKeys;

    public MergedApplicationConfig(ApplicationConfig applicationConfig, ApplicationConfig applicationConfig2) {
        applicationConfig.getClass();
        applicationConfig2.getClass();
        this.first = applicationConfig;
        this.second = applicationConfig2;
        final byte b = 0;
        this.firstKeys = myh.b(new Function0(this) { // from class: x0l
            public final /* synthetic */ MergedApplicationConfig c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                MergedApplicationConfig mergedApplicationConfig = this.c;
                switch (b2) {
                    case 0:
                        return MergedApplicationConfig.firstKeys_delegate$lambda$0(mergedApplicationConfig);
                    default:
                        return MergedApplicationConfig.secondKeys_delegate$lambda$1(mergedApplicationConfig);
                }
            }
        });
        final byte b2 = 1;
        this.secondKeys = myh.b(new Function0(this) { // from class: x0l
            public final /* synthetic */ MergedApplicationConfig c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                MergedApplicationConfig mergedApplicationConfig = this.c;
                switch (b3) {
                    case 0:
                        return MergedApplicationConfig.firstKeys_delegate$lambda$0(mergedApplicationConfig);
                    default:
                        return MergedApplicationConfig.secondKeys_delegate$lambda$1(mergedApplicationConfig);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set firstKeys_delegate$lambda$0(MergedApplicationConfig mergedApplicationConfig) {
        return mergedApplicationConfig.first.keys();
    }

    private final Set<String> getFirstKeys() {
        return (Set) this.firstKeys.getValue();
    }

    private final Set<String> getSecondKeys() {
        return (Set) this.secondKeys.getValue();
    }

    private final Map<String, Object> merge(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        LinkedHashSet linkedHashSetH = nuv.h(map.keySet(), map2.keySet());
        int iA = rjk.a(jz4.q(10, linkedHashSetH));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : linkedHashSetH) {
            String str = (String) obj;
            Object objMerge = map.get(str);
            Object obj2 = map2.get(str);
            if ((objMerge instanceof Map) && (obj2 instanceof Map)) {
                objMerge = merge((Map) objMerge, (Map) obj2);
            } else if (obj2 != null) {
                objMerge = obj2;
            }
            linkedHashMap.put(obj, objMerge);
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set secondKeys_delegate$lambda$1(MergedApplicationConfig mergedApplicationConfig) {
        return mergedApplicationConfig.second.keys();
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public ApplicationConfig config(String path) {
        path.getClass();
        Set<String> firstKeys = getFirstKeys();
        if (!(firstKeys instanceof Collection) || !firstKeys.isEmpty()) {
            Iterator<T> it = firstKeys.iterator();
            while (it.hasNext()) {
                if (c.t((String) it.next(), path.concat("."), false)) {
                    Set<String> secondKeys = getSecondKeys();
                    if (!(secondKeys instanceof Collection) || !secondKeys.isEmpty()) {
                        Iterator<T> it2 = secondKeys.iterator();
                        while (it2.hasNext()) {
                            if (c.t((String) it2.next(), path.concat("."), false)) {
                                return new MergedApplicationConfig(this.first.config(path), this.second.config(path));
                            }
                        }
                    }
                    return this.first.config(path);
                }
            }
        }
        return this.second.config(path);
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public List<ApplicationConfig> configList(String path) {
        path.getClass();
        return CollectionsKt.s0(getFirstKeys().contains(path) ? this.first.configList(path) : y9a.b, getSecondKeys().contains(path) ? this.second.configList(path) : y9a.b);
    }

    public final ApplicationConfig getFirst() {
        return this.first;
    }

    public final ApplicationConfig getSecond() {
        return this.second;
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public Set<String> keys() {
        return nuv.h(getFirstKeys(), getSecondKeys());
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public ApplicationConfigValue property(String path) {
        path.getClass();
        return getFirstKeys().contains(path) ? this.first.property(path) : this.second.property(path);
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public ApplicationConfigValue propertyOrNull(String path) {
        path.getClass();
        return getFirstKeys().contains(path) ? this.first.propertyOrNull(path) : this.second.propertyOrNull(path);
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public Map<String, Object> toMap() {
        return merge(this.second.toMap(), this.first.toMap());
    }
}
