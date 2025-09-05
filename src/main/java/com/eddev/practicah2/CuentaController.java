package com.eddev.practicah2;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")

public class CuentaController {

    private final CuentaService cuentaService;
    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }
    //post
    @PostMapping
    public Cuenta save(@RequestBody Cuenta cuenta){
        return cuentaService.save(cuenta);
    }
    @GetMapping
    public List<Cuenta> findAll(){
        return cuentaService.findAll();
    }


    @GetMapping("/{id}")
    public Cuenta findById(@PathVariable Long id){
        return cuentaService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        cuentaService.deleteById(id);
    }

    @PutMapping
    public Cuenta update(@RequestBody Cuenta cuenta){
        Cuenta cuentaDB = cuentaService.findById(cuenta.getId());
        cuentaDB.setTitular(cuenta.getTitular());
        cuentaDB.setBalance(cuenta.getBalance());

        return cuentaService.update(cuentaDB);
    }

}
