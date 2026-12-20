package uk.org.fancy.AndroidTvHomeKit;

import io.github.hapjava.accessories.TelevisionAccessory;
import io.github.hapjava.characteristics.HomekitCharacteristicChangeCallback;
import io.github.hapjava.characteristics.impl.television.ActiveEnum;
import io.github.hapjava.characteristics.impl.television.RemoteKeyEnum;
import io.github.hapjava.characteristics.impl.television.SleepDiscoveryModeEnum;

import java.util.concurrent.CompletableFuture;

public class D0480TelevisionAccessory implements TelevisionAccessory {
    private final UniversalTvController controller;
    private ActiveEnum activeState = ActiveEnum.ACTIVE;

    public D0480TelevisionAccessory(UniversalTvController controller) {
        this.controller = controller;
    }

    @Override public int getId() { return 1; }
    @Override public CompletableFuture<String> getName() { return CompletableFuture.completedFuture("Google TV (D0480)"); }
    @Override public CompletableFuture<String> getManufacturer() { return CompletableFuture.completedFuture("Anker Nebula"); }
    @Override public CompletableFuture<String> getModel() { return CompletableFuture.completedFuture("D0480"); }
    @Override public CompletableFuture<String> getSerialNumber() { return CompletableFuture.completedFuture("D0480-HK-001"); }
    @Override public CompletableFuture<String> getFirmwareRevision() { return CompletableFuture.completedFuture("1.0.0"); }

    @Override
    public CompletableFuture<ActiveEnum> getActive() {
        return CompletableFuture.completedFuture(activeState);
    }

    @Override
    public CompletableFuture<Void> setActive(ActiveEnum state) {
        this.activeState = state;
        return CompletableFuture.completedFuture(null);
    }

    @Override public void subscribeActive(HomekitCharacteristicChangeCallback callback) {}
    @Override public void unsubscribeActive() {}

    @Override
    public CompletableFuture<Integer> getActiveIdentifier() {
        return CompletableFuture.completedFuture(1);
    }

    @Override
    public CompletableFuture<Void> setActiveIdentifier(Integer value) {
        return CompletableFuture.completedFuture(null);
    }

    @Override public void subscribeActiveIdentifier(HomekitCharacteristicChangeCallback callback) {}
    @Override public void unsubscribeActiveIdentifier() {}

    @Override
    public CompletableFuture<Void> setRemoteKey(RemoteKeyEnum remoteKey) {
        controller.sendRemoteKey(remoteKey.getCode());
        return CompletableFuture.completedFuture(null);
    }

    @Override
    public CompletableFuture<SleepDiscoveryModeEnum> getSleepDiscoveryMode() {
        return CompletableFuture.completedFuture(SleepDiscoveryModeEnum.ALWAYS_DISCOVERABLE);
    }

    @Override public void subscribeSleepDiscoveryMode(HomekitCharacteristicChangeCallback callback) {}
    @Override public void unsubscribeSleepDiscoveryMode() {}
}
