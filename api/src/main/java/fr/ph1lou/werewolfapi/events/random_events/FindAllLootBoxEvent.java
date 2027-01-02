package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.find_all_loot_box")
public class FindAllLootBoxEvent extends GameEvent {
}