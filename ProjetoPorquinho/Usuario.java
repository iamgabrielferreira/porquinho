    public void setTelefone(String tel) {
        if (tel != null) {
            tel = tel.strip();
        }

        if (tel == null || tel.isEmpty()) {
            throw new IllegalArgumentException(
                    "O Porquinho não permite Usuário sem telefone."
            );
        }

        tel = tel.replaceAll("[0-9]", "");

        if (tel.isEmpty()) {
            throw new IllegalArgumentException(
                    "O Porquinho não permite telefone sem números."  // remove tudo que não é dígito
            );
        }

        if (tel.length() < 10 || tel.length() > 11) {
            throw new IllegalArgumentException(
                    "O telefone não contém digitos sufucientes."
            );
        }
        else {
            telefone = tel;
        }
    }