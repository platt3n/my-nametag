package com.mynametag;

import net.fabricmc.api.ClientModInitializer;

public class MyNametagClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		MyNametagConfig.load();
	}
}
