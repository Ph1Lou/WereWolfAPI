package fr.ph1lou.werewolfapi.events.game.timers;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.werewolf_list")
public class WereWolfListEvent extends GameEvent {
}