package com.atm.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.atm.dto.DepositRequest;
import com.atm.entity.Atm_machine;
import com.atm.repository.ATMRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ATMService {

    @Autowired
    private ATMRepository repo;

    // 💰 Deposit Logic
    public Atm_machine deposit(DepositRequest req) {

        Atm_machine atm = repo.findById(1L).orElse(new Atm_machine());
        atm.setId(1L); // ✅ ensure same record is updated

        atm.setNote2000(atm.getNote2000() + req.getNote2000());
        atm.setNote500(atm.getNote500() + req.getNote500());
        atm.setNote200(atm.getNote200() + req.getNote200());
        atm.setNote100(atm.getNote100() + req.getNote100());
        atm.setNote50(atm.getNote50() + req.getNote50());
        atm.setNote20(atm.getNote20() + req.getNote20());
        atm.setNote10(atm.getNote10() + req.getNote10());

        return repo.save(atm);
    }

    // 💳 Withdraw Logic (Greedy Algorithm)
    public Map<Integer, Integer> withdraw(int amount) {

        if (amount % 10 != 0) {
            throw new RuntimeException("Invalid amount");
        }

        Atm_machine atm = repo.findById(1L)
                .orElseThrow(() -> new RuntimeException("ATM not initialized"));

        Map<Integer, Integer> result = new LinkedHashMap<>();
        int[] notes = {2000, 500, 200, 100, 50, 20, 10};

        int remaining = amount;

        for (int note : notes) {

            int available = getAvailable(atm, note);
            int needed = remaining / note;

            int toGive = Math.min(available, needed);

            if (toGive > 0) {
                result.put(note, toGive);
                remaining -= note * toGive;
                updateATM(atm, note, toGive);
            }
        }

        if (remaining != 0) {
            throw new RuntimeException("Cannot dispense exact amount");
        }

        repo.save(atm);
        return result;
    }

    // 📊 Check ATM Status
    public Atm_machine getStatus() {
        return repo.findById(1L).orElseThrow(() -> new RuntimeException("ATM not initialized"));
    }

    // 🔧 Helper Methods
    private int getAvailable(Atm_machine atm, int note) {
        return switch (note) {
            case 2000 -> atm.getNote2000();
            case 500 -> atm.getNote500();
            case 200 -> atm.getNote200();
            case 100 -> atm.getNote100();
            case 50 -> atm.getNote50();
            case 20 -> atm.getNote20();
            case 10 -> atm.getNote10();
            default -> 0;
        };
    }

    private void updateATM(Atm_machine atm, int note, int count) {
        switch (note) {
            case 2000 -> atm.setNote2000(atm.getNote2000() - count);
            case 500 -> atm.setNote500(atm.getNote500() - count);
            case 200 -> atm.setNote200(atm.getNote200() - count);
            case 100 -> atm.setNote100(atm.getNote100() - count);
            case 50 -> atm.setNote50(atm.getNote50() - count);
            case 20 -> atm.setNote20(atm.getNote20() - count);
            case 10 -> atm.setNote10(atm.getNote10() - count);
        }
    }
}